package gr.barlab.negroni

import android.content.Context
import gr.barlab.negroni.admin.UsersRepository
import gr.barlab.negroni.auth.BiometricUnlock
import gr.barlab.negroni.auth.DeviceLogin
import gr.barlab.negroni.auth.PhoneKey
import gr.barlab.negroni.auth.PhoneRepository
import gr.barlab.negroni.auth.SessionRepository
import gr.barlab.negroni.shift.ShiftRepository
import gr.barlab.negroni.catalog.CatalogRepository
import gr.barlab.negroni.orders.OrdersRepository
import gr.barlab.negroni.pos.NoOpPosGateway
import gr.barlab.negroni.pos.PosGateway
import gr.barlab.negroni.profile.ProfileRepository
import gr.barlab.negroni.sync.SyncMonitor
import gr.barlab.negroni.data.FirebaseSetup
import gr.barlab.negroni.auth.Fingerprint

/** Manual dependency injection: one instance per process, created by [NegroniApp]. */
class AppContainer(context: Context) {
    private val firebase = FirebaseSetup.init(context)

    /** False when neither google-services.json nor an emulator host is configured. */
    val isConfigured: Boolean = firebase != null

    private val deviceLogin = DeviceLogin(context)

    /** This phone's profile grid and PIN sign-in. */
    val phone: PhoneRepository? = firebase?.let { PhoneRepository(context, PhoneKey(context), deviceLogin, it.auth, it.api) }

    /** Fingerprint unlock: an optional shortcut after the PIN, on a phone with one profile. */
    val fingerprint: Fingerprint? = phone?.let { Fingerprint(it, BiometricUnlock(context)) }

    val sessions: SessionRepository? = firebase?.let { SessionRepository(deviceLogin, phone!!, it.auth, it.firestore, it.api) }

    val shifts: ShiftRepository? = firebase?.let { ShiftRepository(it.firestore) }

    val users: UsersRepository? = firebase?.let { UsersRepository(it.firestore, it.api) }

    /** Dark, Cream or White, saved per person on this phone. */
    val appearance = gr.barlab.negroni.ui.theme.Appearance(context)

    /** Profile icons and pictures. */
    val profiles: ProfileRepository? = firebase?.let { ProfileRepository(it.firestore, it.api) }

    val catalog: CatalogRepository? = firebase?.let { CatalogRepository(it.firestore, it.api) }

    /** No real POS yet (design only). Swap in JsonExportPosGateway(File(context.filesDir, "pos")) to export JSON. */
    private val pos: PosGateway = NoOpPosGateway

    val sync: SyncMonitor? = firebase?.let { SyncMonitor(context, it.firestore) }

    val orders: OrdersRepository? = firebase?.let { OrdersRepository(it.firestore, pos, sync) }
}

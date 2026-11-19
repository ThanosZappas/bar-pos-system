package gr.barlab.negroni.ui.theme

import android.content.Context
import androidx.core.content.edit
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * The chosen appearance, saved on this phone per person: when someone else signs in on a shared
 * phone they get their own choice. Signed out, the phone keeps the last one used.
 */
class Appearance(context: Context) {
    private val prefs = context.getSharedPreferences("appearance", Context.MODE_PRIVATE)
    private var uid: String? = null
    private val _theme = MutableStateFlow(read(KEY_DEVICE))
    val theme: StateFlow<AppTheme> = _theme.asStateFlow()

    /** Who is signed in now (null: signed out). */
    fun signedIn(uid: String?) {
        this.uid = uid
        _theme.value = if (uid == null) read(KEY_DEVICE) else read(userKey(uid))
    }

    fun choose(theme: AppTheme) {
        _theme.value = theme
        prefs.edit {
            putString(KEY_DEVICE, theme.name)
            uid?.let { putString(userKey(it), theme.name) }
        }
    }

    private fun read(key: String): AppTheme =
        prefs.getString(key, null)?.let { name -> AppTheme.entries.firstOrNull { it.name == name } }
            ?: prefs.getString(KEY_DEVICE, null)?.let { name -> AppTheme.entries.firstOrNull { it.name == name } }
            ?: AppTheme.Dark

    private companion object {
        const val KEY_DEVICE = "device"
        fun userKey(uid: String) = "user:$uid"
    }
}

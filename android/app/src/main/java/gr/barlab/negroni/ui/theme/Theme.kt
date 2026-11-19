package gr.barlab.negroni.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalResources
import androidx.compose.ui.unit.dp

/** Material's roles filled from a palette, so standard components follow the chosen appearance. */
private fun colorScheme(p: BarLabPalette): ColorScheme {
    val base = if (p.isLight) lightColorScheme() else darkColorScheme()
    return base.copy(
        primary = p.Gold,
        onPrimary = p.OnGold,
        primaryContainer = p.GoldTint,
        onPrimaryContainer = p.Gold,
        secondary = p.Desc,
        onSecondary = p.OnGold,
        tertiary = p.Slate,
        background = p.Bg,
        onBackground = p.Text,
        surface = p.Bg,
        onSurface = p.Text,
        surfaceVariant = p.LineFaint,
        onSurfaceVariant = p.Muted,
        surfaceContainer = if (p.isLight) p.Surface else p.LineFaint,
        surfaceContainerLow = if (p.isLight) p.Surface else p.LineFaint,
        surfaceContainerHigh = if (p.isLight) p.Surface else p.LineFaint,
        surfaceContainerHighest = if (p.isLight) p.LineFaint else p.Line,
        outline = p.LineStrong,
        outlineVariant = p.Line,
        error = p.Error,
        onError = if (p.isLight) p.Surface else p.Text,
    )
}

// No border radius on the site: square corners, 2dp at most.
private val BarLabShapes = Shapes(
    extraSmall = RoundedCornerShape(0.dp),
    small = RoundedCornerShape(2.dp),
    medium = RoundedCornerShape(2.dp),
    large = RoundedCornerShape(2.dp),
    extraLarge = RoundedCornerShape(2.dp),
)

/** The app's look in the chosen appearance (Dark by default; Settings → Appearance). */
@Composable
fun BarLabTheme(theme: AppTheme = AppTheme.Dark, content: @Composable () -> Unit) {
    val resources = LocalResources.current
    val typography = remember(resources) { barLabTypography(BarLabFonts(resources)) }
    val palette = Palettes.of(theme)
    val scheme = remember(theme) { colorScheme(palette) }
    CompositionLocalProvider(LocalBarLabPalette provides palette) {
        MaterialTheme(colorScheme = scheme, typography = typography, shapes = BarLabShapes, content = content)
    }
}

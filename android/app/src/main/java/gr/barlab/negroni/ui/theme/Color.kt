package gr.barlab.negroni.ui.theme

import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

/**
 * The colours of one appearance. Dark is barlab.gr/menu.html exactly (design/tokens.md). The light
 * ones keep the identity with a deeper bronze for the gold and darker status colours, so text keeps
 * WCAG AA contrast (4.5:1) on the light backgrounds.
 */
class BarLabPalette(
    val isLight: Boolean,
    val Bg: Color,
    val Surface: Color,
    val Text: Color,
    val Gold: Color,
    val GoldTint: Color,
    /** Text on a gold fill. */
    val OnGold: Color,
    val Desc: Color,
    val Muted: Color,
    val Muted2: Color,
    val Faint: Color,
    val SoftText: Color,
    val Line: Color,
    val LineStrong: Color,
    val LineFaint: Color,
    val Green: Color,
    val Rust: Color,
    val Slate: Color,
    val Error: Color,
)

/** The appearances the person can choose in Settings. Dark is the default. */
enum class AppTheme { Dark, Cream, White }

object Palettes {
    // Values from design/tokens.md (extracted from barlab.gr/menu.html). Keep in sync.
    val Dark = BarLabPalette(
        isLight = false,
        Bg = Color(0xFF111008), Surface = Color(0xB3000000), Text = Color(0xFFE8DFC8),
        Gold = Color(0xFFC9A84C), GoldTint = Color(0x14C9A84C), OnGold = Color(0xFF111008),
        Desc = Color(0xFFB8954A), Muted = Color(0xFF8A7A5A), Muted2 = Color(0xFF6A5F45), Faint = Color(0xFF5A4F35), SoftText = Color(0xFFC8BEA8),
        Line = Color(0xFF2A2416), LineStrong = Color(0xFF4A3F25), LineFaint = Color(0xFF1E1A0F),
        Green = Color(0xFF6A9A6A), Rust = Color(0xFF9A5A3A), Slate = Color(0xFF6A7A9A), Error = Color(0xFFED3C0D),
    )

    /** Warm off-white, like the printed menu. */
    val Cream = BarLabPalette(
        isLight = true,
        Bg = Color(0xFFF7F2E7), Surface = Color(0xFFFFFDF8), Text = Color(0xFF2A2416),
        Gold = Color(0xFF85671C), GoldTint = Color(0x1785671C), OnGold = Color(0xFFFFFDF8),
        Desc = Color(0xFF7D6330), Muted = Color(0xFF6E6045), Muted2 = Color(0xFF7E7058), Faint = Color(0xFFB3A688), SoftText = Color(0xFF3A3222),
        Line = Color(0xFFE3D9C3), LineStrong = Color(0xFFCDBF9F), LineFaint = Color(0xFFECE4D2),
        Green = Color(0xFF3D6E3D), Rust = Color(0xFF9A4526), Slate = Color(0xFF435B8A), Error = Color(0xFFB8320A),
    )

    /** Pure white, brightest in daylight. */
    val White = BarLabPalette(
        isLight = true,
        Bg = Color(0xFFFFFFFF), Surface = Color(0xFFFAF8F3), Text = Color(0xFF141209),
        Gold = Color(0xFF8C6D22), GoldTint = Color(0x148C6D22), OnGold = Color(0xFFFFFFFF),
        Desc = Color(0xFF7A6233), Muted = Color(0xFF665D4C), Muted2 = Color(0xFF7A715F), Faint = Color(0xFFB8B1A2), SoftText = Color(0xFF2A2619),
        Line = Color(0xFFE8E4DA), LineStrong = Color(0xFFD3CDBF), LineFaint = Color(0xFFF0EDE6),
        Green = Color(0xFF3D6E3D), Rust = Color(0xFF9A4526), Slate = Color(0xFF435B8A), Error = Color(0xFFB8320A),
    )

    fun of(theme: AppTheme): BarLabPalette = when (theme) {
        AppTheme.Dark -> Dark
        AppTheme.Cream -> Cream
        AppTheme.White -> White
    }
}

val LocalBarLabPalette = staticCompositionLocalOf { Palettes.Dark }

/** The current appearance's colours (set by BarLabTheme). */
val BarLabColors: BarLabPalette
    @Composable @ReadOnlyComposable get() = LocalBarLabPalette.current

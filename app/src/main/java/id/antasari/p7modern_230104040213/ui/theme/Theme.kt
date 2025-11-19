package id.antasari.p7modern_230104040213.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

// ──────────────────────────────────────────────
//  LIGHT THEME (PUTIH – EMAS)
// ──────────────────────────────────────────────
//
//  • Background    → putih bersih
//  • Surface       → putih lembut
//  • Primary       → gold mewah
//  • Text          → hitam
//
private val LightColorScheme = lightColorScheme(
    primary = GoldPrimary,
    onPrimary = BlackPrimary,

    secondary = GoldDark,
    onSecondary = BlackPrimary,

    background = WhitePrimary,
    onBackground = TextBlack,

    surface = WhiteSoft,
    onSurface = TextBlack,

    error = ErrorRed
)


// ──────────────────────────────────────────────
//  DARK THEME (HITAM – EMAS)
// ──────────────────────────────────────────────
//
//  • Background    → hitam elegan
//  • Surface       → abu gelap halus
//  • Primary       → gold terang untuk kontras
//  • Text          → putih dan emas
//
private val DarkColorScheme = darkColorScheme(
    primary = GoldPrimary,
    onPrimary = BlackPrimary,

    secondary = GoldLight,
    onSecondary = BlackPrimary,

    background = BlackPrimary,
    onBackground = TextWhite,

    surface = BlackSoft,
    onSurface = TextWhite,

    error = ErrorRed
)


// ──────────────────────────────────────────────
//  THEME WRAPPER
//  Menggabungkan Colors, Typography, Shapes
// ──────────────────────────────────────────────
@Composable
fun AppTheme(
    useDarkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colors: ColorScheme = if (useDarkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colors,
        typography = AppTypography,
        shapes = AppShapes,
        content = content
    )
}

package id.antasari.p7modern_230104040213.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

// ──────────────────────────────────────────────
//  TYPOGRAPHY PREMIUM (BLACK – GOLD – WHITE THEME)
//  Clean • Elegant • Modern UI • Material Design 3
// ──────────────────────────────────────────────

// Gunakan font default dulu.
// Kalau nanti kamu mau pakai font custom (Poppins, Inter, dsb), tinggal bilang.

val AppTypography = Typography(

    // ✨ HEADERS / TITLE — Bold & Luxurious
    displayLarge = TextStyle(
        fontSize = 32.sp,
        fontWeight = FontWeight.Bold,
        letterSpacing = 0.sp
    ),
    titleLarge = TextStyle(
        fontSize = 24.sp,
        fontWeight = FontWeight.Bold,
        letterSpacing = 0.sp
    ),
    titleMedium = TextStyle(
        fontSize = 20.sp,
        fontWeight = FontWeight.SemiBold
    ),

    // ✨ BODY TEXT — Clean & Easy to Read
    bodyLarge = TextStyle(
        fontSize = 16.sp,
        fontWeight = FontWeight.Normal,
        letterSpacing = 0.1.sp
    ),
    bodyMedium = TextStyle(
        fontSize = 14.sp,
        fontWeight = FontWeight.Normal,
        letterSpacing = 0.1.sp
    ),

    // ✨ LABEL / BUTTON TEXT — Compact & Strong
    labelLarge = TextStyle(
        fontSize = 14.sp,
        fontWeight = FontWeight.SemiBold,
        letterSpacing = 0.5.sp
    ),
    labelMedium = TextStyle(
        fontSize = 12.sp,
        fontWeight = FontWeight.Medium
    )
)

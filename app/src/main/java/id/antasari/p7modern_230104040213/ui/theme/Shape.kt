package id.antasari.p7modern_230104040213.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.ui.unit.dp

// ──────────────────────────────────────────────
//  SHAPES PREMIUM MATERIAL YOU
//  Smooth Corners • Luxury Feel • Modern UI
// ──────────────────────────────────────────────
//
// Filosofi bentuk:
// • small   : smooth, dipakai untuk chip, textfield, tombol kecil
// • medium  : untuk card utama, tombol besar
// • large   : untuk surface besar (bottom sheet, panel)
//
// Sudut dibuat lebih halus (12dp–28dp) untuk kesan modern dan mahal.
//

val AppShapes = Shapes(
    small = RoundedCornerShape(12.dp),   // Smooth chips & small controls
    medium = RoundedCornerShape(18.dp),  // Cards, textfields, buttons
    large = RoundedCornerShape(28.dp)    // Large UI surfaces
)

package com.universoftgroup.authenticator.ui

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// App palette: near-black ground, violet accent, cyan focus.
object Palette {
    val bg = Color(0xFF07070C)
    val panel = Color(0xFF0E0E17)
    val border = Color(0x3306B6D4)
    val accent = Color(0xFF8B5CF6)
    val cyan = Color(0xFF06B6D4)
    val text = Color(0xFFE4E4E7)
    val muted = Color(0xFFA1A1AA)
    val danger = Color(0xFFF87171)
}

@Composable
fun AppTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = Palette.accent,
            onPrimary = Color.White,
            secondary = Palette.cyan,
            background = Palette.bg,
            surface = Palette.panel,
            surfaceVariant = Palette.panel,
            onBackground = Palette.text,
            onSurface = Palette.text,
            onSurfaceVariant = Palette.muted,
            outline = Palette.border,
            error = Palette.danger,
        ),
        content = content,
    )
}

package com.example.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColorScheme = lightColorScheme(
    primary = SkyBlue,
    onPrimary = Color.White,
    primaryContainer = SkyBg,
    onPrimaryContainer = SlateDark,
    secondary = MeadowGreen,
    onSecondary = Color.White,
    secondaryContainer = MeadowBg,
    onSecondaryContainer = SlateDark,
    tertiary = SunnyYellow,
    background = Color(0xFFF8FAFC),
    surface = Color.White,
    onSurface = SlateDark
)

@Composable
fun MinikCeylanTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LightColorScheme,
        typography = Typography,
        content = content
    )
}

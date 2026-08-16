package com.example.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColorScheme = darkColorScheme(
    primary = CyanNeon,
    onPrimary = Color.Black,
    primaryContainer = GamingSurfaceVariant,
    onPrimaryContainer = CyanNeon,
    secondary = OrangeFlame,
    onSecondary = Color.White,
    secondaryContainer = Color(0xFF3B1D11),
    onSecondaryContainer = OrangeFire,
    tertiary = AmberGold,
    onTertiary = Color.Black,
    background = GamingDarkBg,
    onBackground = TextPrimary,
    surface = GamingCardSurface,
    onSurface = TextPrimary,
    surfaceVariant = GamingSurfaceVariant,
    onSurfaceVariant = TextSecondary,
    outline = BorderGlass,
    outlineVariant = BorderAccent
)

@Composable
fun MyApplicationTheme(
    darkTheme: Boolean = true, // Gaming dark theme by default
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = DarkColorScheme,
        typography = Typography,
        content = content
    )
}

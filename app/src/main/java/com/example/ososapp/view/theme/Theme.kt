package com.example.ososapp.view.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColors = lightColorScheme(
    primary = PrimaryColor,
    onPrimary = OnPrimaryColor,
    primaryContainer = PrimaryLightColor,
    onPrimaryContainer = OnPrimaryColor,
    secondary = SecondaryColor,
    onSecondary = OnSecondaryColor,
    secondaryContainer = SecondaryLightColor,
    onSecondaryContainer = OnSecondaryColor,
    background = BackgroundColor,
    onBackground = OnBackgroundColor,
    surface = SurfaceColor,
    onSurface = OnSurfaceColor
)

private val DarkColors = darkColorScheme(
    primary = PrimaryDarkColor,
    onPrimary = OnPrimaryColor,
    primaryContainer = PrimaryColor,
    onPrimaryContainer = OnPrimaryColor,
    secondary = SecondaryDarkColor,
    onSecondary = OnSecondaryColor,
    secondaryContainer = SecondaryColor,
    onSecondaryContainer = OnSecondaryColor,
    background = Color(0xFF121212),
    onBackground = Color.White,
    surface = Color(0xFF121212),
    onSurface = Color.White
)

@Composable
fun WholesomeTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colors = if (darkTheme) {
        DarkColors
    } else {
        LightColors
    }

    MaterialTheme(
        colorScheme = colors,
        typography = AppTypography,
        content = content
    )
}


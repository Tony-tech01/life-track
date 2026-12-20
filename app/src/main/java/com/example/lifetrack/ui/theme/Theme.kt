package com.example.lifetrack.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext


private val AppDarkColorScheme = darkColorScheme(
    primary = PrimaryGreen,
    onPrimary = Background,
    background = Background,
    onBackground = Color.White,
    surface = CardColor,
    onSurface = Color.White,
    secondaryContainer = PrimaryGreen.copy(alpha = 0.2f), // NavigationBar active pill
    onSecondaryContainer = PrimaryGreen                   // NavigationBar active icon
)


private val AppLightColorScheme = lightColorScheme(
    primary = PrimaryGreen,
    onPrimary = Color.White,
    background = Color(0xFFF6F8F7), // Soft light background
    onBackground = Color(0xFF121413),
    surface = Color.White,          // Light card / bottom bar surface
    onSurface = Color(0xFF121413),
    secondaryContainer = PrimaryGreen.copy(alpha = 0.15f),
    onSecondaryContainer = PrimaryGreen
)

@Composable
fun LifeTrackTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> AppDarkColorScheme
        else -> AppLightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = AppTypography,
        content = content
    )
}
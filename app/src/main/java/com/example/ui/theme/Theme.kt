package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColorScheme = lightColorScheme(
    primary = KidPrimary,
    onPrimary = Color.White,
    primaryContainer = KidSecondary,
    secondary = KidSecondary,
    onSecondary = Color.White,
    tertiary = KidAccentOrange,
    background = KidBackground,
    onBackground = KidTextPrimary,
    surface = KidSurface,
    onSurface = KidTextPrimary,
    surfaceVariant = Color(0xFFF1F5F9),
    error = KidDanger,
)

@Composable
fun MBSmartKidsTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    MaterialTheme(
        colorScheme = LightColorScheme,
        typography = Typography,
        content = content
    )
}


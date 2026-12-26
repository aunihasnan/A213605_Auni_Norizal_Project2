package com.example.a213605_aunifatinahbintinorhasnan_norizal_lab4.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val DarkColorScheme = darkColorScheme(
    primary = SPink1,
    secondary = SPink2,
    tertiary = SPink3,
    background = SPink3,
    surface = SPink2,
    onPrimary = DPink1,
    onSecondary = DPink1,
    onTertiary = DPink1,
    onBackground = DPink1,
    onSurface = DPink1
)

private val LightColorScheme = lightColorScheme(
    primary = DPink1,
    secondary = DPink2,
    tertiary = DPink3,
    background = SPink3,
    surface = SPink2,
    onPrimary = SPink3,
    onSecondary = DPink1,
    onTertiary = SPink3,
    onBackground = DPink1,
    onSurface = DPink1
)

@Composable
fun A213605_AuniFatinahBintiNorHasnan_Norizal_Lab4Theme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
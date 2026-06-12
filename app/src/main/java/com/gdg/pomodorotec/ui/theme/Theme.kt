package com.gdg.pomodorotec.ui.theme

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

private val DarkColorScheme = darkColorScheme(
    primary = Blue80,
    secondary = Purple80,
    tertiary = Gold80,
    background = DarkBackground,
    surface = DarkSurface,
    surfaceVariant = Color(0xFF26283A),
    tertiaryContainer = Color(0xFF4A3900),
    onTertiaryContainer = Color(0xFFFFE6A6)
)

private val LightColorScheme = lightColorScheme(
    primary = Blue40,
    secondary = Purple40,
    tertiary = Gold40,
    background = LightBackground,
    surface = LightSurface,
    surfaceVariant = Color(0xFFEAF0FF),
    primaryContainer = Color(0xFFE2E8FF),
    secondaryContainer = Color(0xFFECDDFF),
    tertiaryContainer = Color(0xFFFFE8A8),
    onTertiaryContainer = Color(0xFF3B2A00)
)

@Composable
fun RopaCheckTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}

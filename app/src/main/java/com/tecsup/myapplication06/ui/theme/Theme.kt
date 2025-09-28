package com.tecsup.myapplication06.ui.theme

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

val PastelYellow = Color(0xFFFFF8E1)
val PastelPink = Color(0xFFFFC1CC)
val PastelGreen = Color(0xFFC8E6C9)
val PastelBlue = Color(0xFFE1F5FE)
val PastelOrange = Color(0xFFFFE0B2)
val PastelPurple = Color(0xFFF3E5F5)

private val LightColorScheme = lightColorScheme(
    primary = PastelYellow,
    secondary = PastelGreen,
    tertiary = PastelOrange,
    background = PastelYellow,
    surface = Color.White,
    onPrimary = Color.Black,
    onSecondary = Color.Black,
    onTertiary = Color.Black,
    onBackground = Color.Black,
    onSurface = Color.Black
)

private val DarkColorScheme = darkColorScheme(
    primary = PastelPurple,
    secondary = PastelBlue,
    tertiary = PastelPink
)

@Composable
fun MyApplication06Theme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = true,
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
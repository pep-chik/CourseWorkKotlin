package com.example.courseworkkotlin.ui.theme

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
    primary = SkyBlue80,
    secondary = SlateBlue80,
    tertiary = Rose80,
    background = Color(0xFF172033),
    surface = Color(0xFF202941),
    surfaceVariant = Color(0xFF293451),
    outline = Color(0xFF48597F),
    onPrimary = AppTextPrimary,
    onSecondary = AppTextPrimary,
    onBackground = AppTextPrimary,
    onSurface = AppTextPrimary,
    onSurfaceVariant = AppTextPrimary
)

private val LightColorScheme = lightColorScheme(
    primary = SkyBlue40,
    secondary = SlateBlue40,
    tertiary = Rose40,
    background = AppBackground,
    surface = AppSurface,
    surfaceVariant = AppSurfaceVariant,
    outline = AppBorder,
    onPrimary = AppTextPrimary,
    onSecondary = AppTextPrimary,
    onBackground = AppTextPrimary,
    onSurface = AppTextPrimary,
    onSurfaceVariant = AppTextPrimary,
    errorContainer = AppErrorContainer
)

@Composable
fun CourseWorkKotlinTheme(
    darkTheme: Boolean = false,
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

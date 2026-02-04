package com.tenantlord.app.ui

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val LightColors = lightColorScheme(
    primary = Color(0xFF2C6E49),
    secondary = Color(0xFF4C956C),
    tertiary = Color(0xFFFFC857)
)

private val DarkColors = darkColorScheme(
    primary = Color(0xFF8ECF9B),
    secondary = Color(0xFF6FBF91),
    tertiary = Color(0xFFFFD166)
)

@Composable
fun TenantLordTheme(content: @Composable () -> Unit) {
    val view = LocalView.current
    if (!LocalInspectionMode.current) {
        SideEffect {
            val window = (view.context as? Activity)?.window
            window?.let { WindowCompat.setDecorFitsSystemWindows(it, false) }
        }
    }

    MaterialTheme(
        colorScheme = if (isSystemInDarkTheme()) DarkColors else LightColors,
        content = content
    )
}

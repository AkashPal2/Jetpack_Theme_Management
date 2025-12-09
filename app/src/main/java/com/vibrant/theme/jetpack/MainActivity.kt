package com.vibrant.theme.jetpack

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import com.vibrant.theme.jetpack.ui.theme.AppThemeMode
import com.vibrant.theme.jetpack.ui.theme.MyAppTheme
import com.vibrant.theme.jetpack.ui.theme.ThemeManager

class MainActivity : ComponentActivity() {
    private val themeManager: ThemeManager by viewModels()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val mode by themeManager.themeMode.collectAsState()
            val isDark = when (mode) {
                AppThemeMode.SYSTEM -> isSystemInDarkTheme()
                AppThemeMode.DARK -> true
                AppThemeMode.LIGHT -> false
            }
            MyAppTheme(darkTheme = isDark) {
                HomeScreen(themeManager)
            }
        }
    }
}





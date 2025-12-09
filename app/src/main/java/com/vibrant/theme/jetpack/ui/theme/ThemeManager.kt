package com.vibrant.theme.jetpack.ui.theme

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

enum class AppThemeMode { LIGHT, DARK, SYSTEM }

class ThemeManager : ViewModel() {
    private val _themeMode = MutableStateFlow(AppThemeMode.SYSTEM)
    val themeMode = _themeMode.asStateFlow()

    fun setTheme(mode: AppThemeMode) {
        _themeMode.value = mode
    }
}
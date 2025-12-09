package com.vibrant.theme.jetpack

import androidx.compose.runtime.Stable
import androidx.compose.ui.graphics.Color

@Stable
data class AppColors(
    val statusBar: Color,
    val background: Color,
    val text: Color,
    val card: Color,
    val primary: Color,
    val isLight: Boolean
)
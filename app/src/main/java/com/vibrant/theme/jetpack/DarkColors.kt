package com.vibrant.theme.jetpack

import androidx.compose.ui.graphics.Color

object DarkColors {
    //val StatusBar = Color(0xFF000000)
    val StatusBar = Color.Red
    val Background = Color(0xFF121212)
    val Text = Color(0xFFFFFFFF)
    val Card = Color(0xFF1E1E1E)
    val Primary = Color(0xFF90CAF9)

    val Theme = AppColors(
        statusBar = StatusBar,
        background = Background,
        text = Text,
        card = Card,
        primary = Primary,
        isLight = false
    )
}
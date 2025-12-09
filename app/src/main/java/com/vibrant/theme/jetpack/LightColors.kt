package com.vibrant.theme.jetpack

import androidx.compose.ui.graphics.Color

object LightColors {

    val StatusBar = Color.White
    //val StatusBar = Color(0xFFFFFFFF)
    val Background = Color(0xFFF8F9FA)
    val Text = Color(0xFF000000)
    val Card = Color(0xFFFFFFFF)
    val Primary = Color(0xFF1565C0)

    val Theme = AppColors(
        statusBar = StatusBar,
        background = Background,
        text = Text,
        card = Card,
        primary = Primary,
        isLight = true
    )
}
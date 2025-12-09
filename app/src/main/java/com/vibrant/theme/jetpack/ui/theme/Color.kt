package com.vibrant.theme.jetpack.ui.theme

import androidx.compose.runtime.Stable
import androidx.compose.ui.graphics.Color
@Stable
data class AppColors(
    val statusBar: Color,
    val primary: Color,
    val secondary: Color,
    val tertiary: Color,
    val background: Color,
    val text: Color,
    val card: Color,
    val isLight: Boolean
)


object DarkColors {
    val d_StatusBar = Color.Red

    val d_Primary =Color(0xFFF8F9FA)

    val d_Secondary = Color(0xFFF8F9FA)

    val d_Tertiary = Color(0xFFF8F9FA)
    val d_Background = Color(0xFF121212)
    val d_Text = Color(0xFFFFFFFF)
    val d_Card = Color(0xFF1E1E1E)

    val Theme = AppColors(
        statusBar = d_StatusBar,
        primary = d_Primary,
        secondary = d_Secondary,
        tertiary = d_Tertiary,
        background = d_Background,
        text = d_Text,
        card = d_Card,
        isLight = false
    )
}

object LightColors {
    val l_StatusBar = Color.White
    val l_Primary = Color(0xFF1565C0)
    val l_Secondary = Color(0xFFF8F9FA)
    val l_Tertiary = Color(0xFFF8F9FA)
    val l_Background = Color(0xFFF8F9FA)
    val l_Text = Color(0xFF000000)
    val l_Card = Color(0xFFFFFFFF)

    val Theme = AppColors(
        statusBar = l_StatusBar,
        primary = l_Primary,
        secondary = l_Secondary,
        tertiary = l_Tertiary,
        background = l_Background,
        text = l_Text,
        card = l_Card,
        isLight = true
    )
}
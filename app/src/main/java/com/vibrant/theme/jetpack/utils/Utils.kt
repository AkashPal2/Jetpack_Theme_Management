package com.vibrant.theme.jetpack.utils

import androidx.activity.compose.LocalActivity
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.windowInsetsTopHeight
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

object Utils {
    @Composable
    fun StatusBarSetup(
        color: Color,
        darkIcons: Boolean
    ) {
        StatusBarIconsColor(darkIcons)
        Box(
            modifier = Modifier.Companion
                .fillMaxWidth()
                .windowInsetsTopHeight(WindowInsets.Companion.statusBars)
                .background(color)
        )
    }


    @Composable
    private fun StatusBarIconsColor(darkIcons: Boolean) {
        val activity = LocalActivity.current
        val view = LocalView.current
        SideEffect {
            WindowCompat.getInsetsController(activity?.window, view).isAppearanceLightStatusBars =
                darkIcons
        }
    }

}
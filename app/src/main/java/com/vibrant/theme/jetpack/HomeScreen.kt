package com.vibrant.theme.jetpack

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.vibrant.theme.jetpack.ui.theme.AppTheme
import com.vibrant.theme.jetpack.ui.theme.AppThemeMode
import com.vibrant.theme.jetpack.ui.theme.ThemeManager
import com.vibrant.theme.jetpack.utils.BaseScreen


@Composable
fun HomeScreen(vm: ThemeManager) {
    BaseScreen(
        statusBarColor = AppTheme.colors.statusBar,
        darkIcons = AppTheme.colors.isLight,
        backgroundColor = AppTheme.colors.background
    )
    {
        Column(
            Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            Text("Custom Theme Example", color = AppTheme.colors.text)

            Button(
                onClick = { vm.setTheme(AppThemeMode.LIGHT) },
                colors = ButtonDefaults.buttonColors(containerColor = AppTheme.colors.primary)
            ) {
                Text("Light Theme")
            }

            Button(
                onClick = { vm.setTheme(AppThemeMode.DARK) },
                colors = ButtonDefaults.buttonColors(containerColor = AppTheme.colors.primary)
            ) {
                Text("Dark Theme")
            }

            Button(onClick = { vm.setTheme(AppThemeMode.SYSTEM) }) {
                Text("System Theme")
            }
        }
    }
}

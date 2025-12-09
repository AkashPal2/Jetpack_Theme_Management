package com.vibrant.theme.jetpack

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.vibrant.theme.jetpack.ui.theme.JetpackTheme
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


@Composable
fun HomeScreen1(vm: ThemeManager) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AppTheme.colors.background)
            .padding(20.dp)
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




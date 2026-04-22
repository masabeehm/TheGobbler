package com.example.thegobbler

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.thegobbler.navigation.AppNavigation
import com.example.thegobbler.ui.theme.TheGobblerTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TheGobblerTheme {
                AppNavigation()
            }
        }
    }
}
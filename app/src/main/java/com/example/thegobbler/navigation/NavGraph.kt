package com.example.thegobbler.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.thegobbler.screens.HomeScreen
import com.example.thegobbler.screens.LogScreen
import com.example.thegobbler.screens.SummaryScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "home"
    ) {
        composable("home") {
            HomeScreen(navController = navController)
        }
        composable("log") {
            LogScreen(navController = navController)
        }
        composable("summary") {
            SummaryScreen(navController = navController)
        }
    }
}
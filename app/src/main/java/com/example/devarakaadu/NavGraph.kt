package com.example.devarakaadu

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun NavGraph() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "home"
    ) {

        composable("home") {
            HomeScreen(navController)
        }

        composable("map") {
            MapScreen(navController)
        }

        composable("report") {
            ReportScreen(navController)
        }

        composable("scan") {
            SpeciesScanScreen(navController)
        }

    }
}
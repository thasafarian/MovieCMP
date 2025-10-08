package org.example.project


import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

import org.jetbrains.compose.ui.tooling.preview.Preview


sealed class BottomNavItem(val route: String, val label: String) {
    object Home : BottomNavItem("home", "Home")
    object ComingSoon : BottomNavItem("coming_soon", "Coming Soon")
    object Downloads : BottomNavItem("downloads", "Downloads")
    object Profile : BottomNavItem("profile", "Profile")
}

@Composable
@Preview
fun App() {

    MaterialTheme {
        val navController = rememberNavController()

        Scaffold(
            bottomBar = {
                BottomAppBar(navController)
            }
        ) { innerPadding ->
            NavHost(
                navController = navController,
                startDestination = BottomNavItem.Home.route,
                modifier = Modifier.fillMaxSize().padding(innerPadding)
            ) {
                composable(BottomNavItem.Home.route) { HomeScreen() }
                composable(BottomNavItem.ComingSoon.route) { ComingSoonScreen() }
                composable(BottomNavItem.Downloads.route) { DownloadsScreen() }
                composable(BottomNavItem.Profile.route) { ProfileScreen() }
            }
        }
    }
}
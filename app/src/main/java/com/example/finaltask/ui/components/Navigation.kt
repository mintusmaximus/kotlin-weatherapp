package com.example.finaltask.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.finaltask.ui.screens.HomeScreen
import com.example.finaltask.ui.screens.SecondScreen

@Composable
fun Navigation(modifier: Modifier = Modifier) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "home",
    ) {
        composable(route = "home")
        {
            HomeScreen(navController, modifier)
        }
        composable(route = "second")
        {
            SecondScreen(navController, modifier)
        }
    }
}
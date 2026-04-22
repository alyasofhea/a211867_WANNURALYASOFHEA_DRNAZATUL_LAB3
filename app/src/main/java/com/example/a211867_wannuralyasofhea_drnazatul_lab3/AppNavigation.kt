package com.example.a211867_wannuralyasofhea_drnazatul_lab3

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.a211867_wannuralyasofhea_drnazatul_lab3.screens.HomeScreen
import com.example.a211867_wannuralyasofhea_drnazatul_lab3.screens.MoodTrackerScreen
import com.example.a211867_wannuralyasofhea_drnazatul_lab3.screens.ProfileFormScreen
import com.example.a211867_wannuralyasofhea_drnazatul_lab3.screens.SummaryScreen
import com.example.a211867_wannuralyasofhea_drnazatul_lab3.viewmodel.UserViewModel

@Composable
fun AppNavigation(
    navController: NavHostController = rememberNavController(),
    viewModel: UserViewModel = viewModel()
) {
    NavHost(
        navController = navController,
        startDestination = "home"
    ) {
        composable("home") {
            HomeScreen(
                viewModel = viewModel,
                onNavigateToProfile = { navController.navigate("profile") },
                onNavigateToMood = { navController.navigate("mood") }
            )
        }
        composable("profile") {
            ProfileFormScreen(
                viewModel = viewModel,
                onNavigateBack = { navController.popBackStack() },
                onNavigateToSummary = { navController.navigate("summary") }
            )
        }
        composable("mood") {
            MoodTrackerScreen(
                viewModel = viewModel,
                onNavigateBack = { navController.popBackStack() },
                onNavigateToSummary = { navController.navigate("summary") }
            )
        }
        composable("summary") {
            SummaryScreen(
                viewModel = viewModel,
                onNavigateHome = {
                    navController.navigate("home") {
                        popUpTo("home") { inclusive = true }
                    }
                }
            )
        }
    }
}

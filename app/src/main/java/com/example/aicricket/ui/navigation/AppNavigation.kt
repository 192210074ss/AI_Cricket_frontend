package com.example.aicricket.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.aicricket.ui.dashboard.DashboardScreen
import com.example.aicricket.ui.skills.SkillSelectionScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "dashboard") {
        composable("dashboard") {
            DashboardScreen(onStartAnalysis = { navController.navigate("skill_selection") })
        }
        composable("skill_selection") {
            SkillSelectionScreen(onBack = { navController.popBackStack() })
        }
    }
}

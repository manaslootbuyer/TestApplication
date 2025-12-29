package com.ed.testapplication.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.ed.testapplication.feature.users.UsersScreen
import com.ed.testapplication.feature.userdetails.UserDetailsScreen

@Composable
fun AppNavGraph() {
    val navController = rememberNavController()

    NavHost(navController, startDestination = "users") {
        composable("users") {
            UsersScreen {
                navController.navigate("details/$it")
            }
        }
        composable(
            route = "details/{id}",
            arguments = listOf(navArgument("id") { type = NavType.LongType })
        ) {
            UserDetailsScreen(
                onBack = { navController.popBackStack() }
            )
        }
    }
}

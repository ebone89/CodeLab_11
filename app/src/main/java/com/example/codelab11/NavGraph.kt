package com.example.codelab11

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument

/**
 * Navigation routes used throughout the app.
 * "home" — the recipe grid screen.
 * "detail/{recipeId}" — the recipe detail screen; recipeId is passed as a nav argument.
 */
object Routes {
    const val HOME = "home"
    const val DETAIL = "detail/{recipeId}"

    /** Helper to build a detail route for a specific recipe */
    fun detailRoute(recipeId: Int) = "detail/$recipeId"
}

/**
 * NavGraph defines the navigation structure using Jetpack Navigation Compose.
 *
 * Navigation flow:
 *   HomeScreen (grid tap) → navController.navigate(Routes.detailRoute(id))
 *                         → NavHost routes to DetailScreen with recipeId argument
 *   DetailScreen (back)   → navController.popBackStack() → returns to HomeScreen
 *
 * A single shared ViewModel instance is used so that favorite state is consistent
 * across both screens without extra synchronization.
 */
@Composable
fun RecipeNavGraph(navController: NavHostController) {
    // Shared ViewModel scoped to the activity so both screens see the same state
    val viewModel: RecipeViewModel = viewModel()

    NavHost(navController = navController, startDestination = Routes.HOME) {

        // Home screen — displays the recipe grid
        composable(Routes.HOME) {
            HomeScreen(
                viewModel = viewModel,
                onRecipeClick = { recipeId ->
                    // Navigate to the detail screen, passing the recipe ID
                    navController.navigate(Routes.detailRoute(recipeId))
                }
            )
        }

        // Detail screen — displays full recipe info
        composable(
            route = Routes.DETAIL,
            arguments = listOf(
                navArgument("recipeId") { type = NavType.IntType }
            )
        ) { backStackEntry ->
            // Extract the recipeId from the navigation arguments
            val recipeId = backStackEntry.arguments?.getInt("recipeId") ?: return@composable
            DetailScreen(
                recipeId = recipeId,
                viewModel = viewModel,
                onBack = { navController.popBackStack() }
            )
        }
    }
}

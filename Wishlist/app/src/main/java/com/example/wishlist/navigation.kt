package com.example.wishlist

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument

@Composable
fun NavigationGraph(
    navController: NavHostController,
    wishViewModel: WishViewModel = viewModel()
) {

    NavHost(
        navController = navController,
        startDestination = Screen.home.obj
    ) {

        composable(Screen.home.obj) {
            Homeview(
                navController = navController,
                viewModel = wishViewModel
            )
        }

        composable(
            route = Screen.add.obj + "/{id}",
            arguments = listOf(
                navArgument("id") {
                    type = NavType.LongType
                    defaultValue = 0L
                }
            )
        ) { entry ->
            val id = entry.arguments?.getLong("id") ?: 0L
            AddEditDetailView(id, wishViewModel, navController)
        }
    }
}

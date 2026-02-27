package com.chicagojoker.pawrtner.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.chicagojoker.pawrtner.presentation.ui.screens.breeds.BreedListRoute
import com.chicagojoker.pawrtner.presentation.ui.screens.WelcomePawrtnerScreen

@Composable
fun PawrtnerNav() {
    val nav = rememberNavController()

    NavHost(navController = nav, startDestination = Routes.Welcome.route) {
        composable(Routes.Welcome.route) {
            WelcomePawrtnerScreen(
                onGetStarted = {
                    nav.navigate(Routes.Breeds.route) {
                        popUpTo(Routes.Welcome.route) { inclusive = true } // don’t come back on back press
                    }
                }
            )
        }
        composable(Routes.Breeds.route) {
            BreedListRoute() // this one will use a ViewModel
        }
    }
}

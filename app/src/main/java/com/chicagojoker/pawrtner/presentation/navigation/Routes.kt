package com.chicagojoker.pawrtner.presentation.navigation

sealed class Routes(val route : String) {
    data object Welcome : Routes("welcome")
    data object Breeds  : Routes("breeds")
}
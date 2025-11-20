package com.example.otbor

sealed class NavRoutes(val route: String) {
    data object SignInScreen: NavRoutes("SignInScreen")
}
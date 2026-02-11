package com.johnpaulcas.composenavigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import com.johnpaulcas.composenavigation.features.login.LoginDestination
import com.johnpaulcas.composenavigation.features.login.loginScreen
import com.johnpaulcas.composenavigation.features.register.navigateToRegister
import com.johnpaulcas.composenavigation.features.register.registerScreen


@Composable
fun App() {
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = LoginDestination
    ) {
        loginScreen(
            onNavigationToMain = {},
            onNivationToSignUp = {
                navController.navigateToRegister()
            }
        )
        registerScreen(
            onNavigateToMain = {},
            onNavigateUp = {
                navController.navigateUp()
            }
        )
    }
}



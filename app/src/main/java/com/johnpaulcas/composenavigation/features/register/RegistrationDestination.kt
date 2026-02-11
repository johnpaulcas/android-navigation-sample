package com.johnpaulcas.composenavigation.features.register

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import kotlinx.serialization.Serializable

@Serializable
data object RegistrationDestination

fun NavGraphBuilder.registerScreen(
    onNavigateToMain: () -> Unit,
    onNavigateUp: () -> Unit
) {
    composable<RegistrationDestination>() {
        RegisterScreen(
            onNavigateToMain = onNavigateToMain,
            onNavigateUp = onNavigateUp
        )
    }
}

fun NavController.navigateToRegister() {
    navigate(RegistrationDestination)
}
package com.johnpaulcas.composenavigation.features.login

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import kotlinx.serialization.Serializable


@Serializable
data object LoginDestination

fun NavGraphBuilder.loginScreen(
    onNavigationToMain: () -> Unit,
    onNivationToSignUp: () -> Unit
) {
    composable<LoginDestination> {
        LoginScreen(
            onNavigateToMain = onNavigationToMain,
            onNavigateToSignUp = onNivationToSignUp
        )
    }
}
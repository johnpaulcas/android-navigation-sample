package com.johnpaulcas.composenavigation.features.emaildetails

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.johnpaulcas.composenavigation.ui.theme.ComposeNavigationTheme

@Composable
fun EmailDetailsScreen(
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "Email Screen"
        )
    }
}

@Preview(showBackground = true)
@Composable
fun MainScreenPreview() {
    ComposeNavigationTheme {
        EmailDetailsScreen(
        )
    }
}

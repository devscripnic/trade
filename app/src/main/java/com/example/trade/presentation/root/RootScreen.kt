package com.example.trade.presentation.root

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.rememberNavController
import com.example.trade.app.navigation.BottomNavHost
import com.example.trade.presentation.design.theme.AppTheme
import com.example.trade.presentation.root.view.CustomBottomBar


@Composable
fun RootScreen() {
    val navController = rememberNavController()

    Scaffold(
        containerColor = AppTheme.colors.background.screen,
        bottomBar = {
            CustomBottomBar(
                navController,
            )
        }
    ) { padding ->
        Box(
            Modifier
                .padding(padding)
        ) {
            BottomNavHost(navController)
        }
    }
}
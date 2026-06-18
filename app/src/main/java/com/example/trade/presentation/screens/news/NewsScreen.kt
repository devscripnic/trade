package com.example.trade.presentation.screens.news

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController

@Composable
fun NewsScreen(
    navController: NavHostController
) {

    Column {
        Text(text = "News")

        Button(
            onClick = {
                // позже здесь будет navigate в settings / login
            }
        ) {
            Text("Go to settings")
        }
    }
}
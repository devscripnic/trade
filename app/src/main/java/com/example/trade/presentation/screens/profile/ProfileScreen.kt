package com.example.trade.presentation.screens.profile

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController

@Composable
fun ProfileScreen(
    navController: NavHostController
) {

    Column {
        Text(text = "Profile")

        Button(
            onClick = {
                // позже здесь будет navigate в settings / login
            }
        ) {
            Text("Go to settings")
        }
    }
}
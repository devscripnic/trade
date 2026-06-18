package com.example.trade.presentation.screens.market

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import com.example.trade.presentation.app.vm.AppIntent
import com.example.trade.presentation.locals.LocalAppVm

@Composable
fun MarketScreen(
    navController: NavHostController
) {
    val vm = LocalAppVm.current


    Column(modifier = Modifier.fillMaxSize()) {

        Text(text = "Market")

        Button(
            onClick = {
                vm.onIntent(AppIntent.ToggleTheme)
            }
        ) {
            Text("Go to settings")
        }
    }
}
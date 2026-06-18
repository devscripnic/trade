package com.example.trade.app.navigation.graph

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.example.trade.app.navigation.routes.Graphs
import com.example.trade.app.navigation.routes.Screens
import com.example.trade.presentation.screens.market.MarketScreen

fun NavGraphBuilder.marketGraph(
    navController: NavHostController
) {
    navigation(
        route = Graphs.MARKET,
        startDestination = Screens.MARKET
    ) {
        composable(Screens.MARKET) { MarketScreen(navController) }
    }
}
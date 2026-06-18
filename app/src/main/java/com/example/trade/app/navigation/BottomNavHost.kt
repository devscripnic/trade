package com.example.trade.app.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import com.example.trade.app.navigation.graph.marketGraph
import com.example.trade.app.navigation.graph.newsGraph
import com.example.trade.app.navigation.graph.profileGraph
import com.example.trade.app.navigation.routes.Graphs

@Composable
fun BottomNavHost(navController: NavHostController) {

    NavHost(
        navController = navController,
        startDestination = Graphs.MARKET
    ) {
        marketGraph(navController)
        newsGraph(navController)
        profileGraph(navController)
    }
}
package com.example.trade.presentation.root.view

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Newspaper
import androidx.compose.material.icons.filled.Person
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.trade.app.navigation.routes.Graphs

sealed class BottomNavItem(
    val route: String,
    val icon: ImageVector,
    val label: String
) {
    data object Market : BottomNavItem(Graphs.MARKET, Icons.Default.Home, "Market")
    data object News : BottomNavItem(Graphs.NEWS, Icons.Default.Newspaper, "News")
    data object Profile : BottomNavItem(Graphs.PROFILE, Icons.Default.Person, "Profile")
}
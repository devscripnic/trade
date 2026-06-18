package com.example.trade.presentation.app.vm

import com.example.trade.presentation.design.theme.ThemeMode

data class AppState(
    val isAppReady: Boolean = false,
    val themeMode: ThemeMode = ThemeMode.DARK
)
package com.example.trade.presentation.app.vm

sealed class AppIntent {

    data object InitApp : AppIntent()

    data object ToggleTheme : AppIntent()
}
package com.example.trade.presentation.app

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.trade.presentation.design.theme.ThemeMode
import com.example.trade.presentation.app.vm.AppVm
import com.example.trade.presentation.locals.LocalAppVm
import com.example.trade.presentation.root.RootScreen
import androidx.compose.runtime.collectAsState
import com.example.trade.presentation.design.theme.AppColorScheme.DarkColorScheme
import com.example.trade.presentation.design.theme.AppColorScheme.LightColorScheme

@Composable
fun AppContent() {
    val appState by LocalAppVm.current.state.collectAsStateWithLifecycle()

    AppThemeProvider(
        isDarkTheme = appState.themeMode == ThemeMode.DARK
    ) {
        RootScreen()
    }
}
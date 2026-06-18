package com.example.trade.presentation.app

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import com.example.trade.presentation.design.theme.AppColorScheme.DarkColorScheme
import com.example.trade.presentation.design.theme.AppColorScheme.LightColorScheme
import com.example.trade.presentation.design.theme.AppTypography
import com.example.trade.presentation.locals.LocalAppColors
import com.example.trade.presentation.locals.LocalAppTypography

@Composable
fun AppThemeProvider(
    isDarkTheme: Boolean,
    content: @Composable () -> Unit
) {
    val colorsScheme =
        if (isDarkTheme) DarkColorScheme else LightColorScheme

    CompositionLocalProvider(
        LocalAppColors provides colorsScheme,
        LocalAppTypography provides AppTypography
    ) {
        content()
    }
}
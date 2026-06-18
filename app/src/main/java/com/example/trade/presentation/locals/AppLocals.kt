package com.example.trade.presentation.locals

import androidx.compose.runtime.staticCompositionLocalOf
import com.example.trade.presentation.app.vm.AppVm
import com.example.trade.presentation.design.colors.AppColors
import com.example.trade.presentation.design.typography.AppTypography

val LocalAppVm =
    staticCompositionLocalOf<AppVm> {
        error("AppSettingsViewModel not provided")
    }

val LocalAppColors = staticCompositionLocalOf<AppColors> {
    error("AppColors not provided")
}

val LocalAppTypography = staticCompositionLocalOf<AppTypography> {
    error("AppTypography not provided")
}
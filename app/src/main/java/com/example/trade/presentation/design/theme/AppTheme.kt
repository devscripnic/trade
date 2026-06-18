package com.example.trade.presentation.design.theme

import androidx.compose.runtime.Composable
import com.example.trade.presentation.design.colors.AppColors
import com.example.trade.presentation.design.typography.AppTypography
import com.example.trade.presentation.locals.LocalAppColors
import com.example.trade.presentation.locals.LocalAppTypography

object AppTheme {

    val colors: AppColors
        @Composable
        get() = LocalAppColors.current

    val typography: AppTypography
        @Composable
        get() = LocalAppTypography.current
}
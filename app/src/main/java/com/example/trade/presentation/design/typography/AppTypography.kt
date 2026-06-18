package com.example.trade.presentation.design.typography

import androidx.compose.runtime.Immutable

@Immutable
data class AppTypography(
    val display: TypographyScale,
    val headline: TypographyScale,
    val title: TypographyScale,
    val body: TypographyScale,
    val label: TypographyScale
)
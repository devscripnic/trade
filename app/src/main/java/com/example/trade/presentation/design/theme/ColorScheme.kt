package com.example.trade.presentation.design.theme

import androidx.compose.ui.graphics.Color
import com.example.trade.presentation.design.colors.AppColors
import com.example.trade.presentation.design.colors.BackgroundColors
import com.example.trade.presentation.design.colors.TextColors

object AppColorScheme {

    val LightColorScheme = AppColors(
        background = BackgroundColors(
            screen = Color(0xFFCE1C1C),
            surface = Color(0xFFF5F5F5),
            card = Color.White
        ),
        text = TextColors(
            primary = Color.Black,
            secondary = Color.Gray,
            disabled = Color.LightGray
        ),
    )

    val DarkColorScheme = AppColors(
        background = BackgroundColors(
            screen = Color(0xFF03A9F4),
            surface = Color(0xFF643C3C),
            card = Color(0xFF242424)
        ),
        text = TextColors(
            primary = Color.White,
            secondary = Color(0xFFB3B3B3),
            disabled = Color(0xFF666666)
        ),
    )
}
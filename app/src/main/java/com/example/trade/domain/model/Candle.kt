package com.example.trade.domain.model

import kotlin.time.Instant

data class Candle(
    val timestamp: Instant,
    val open: Double,
    val high: Double,
    val low: Double,
    val close: Double
)

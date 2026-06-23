package com.example.trade.domain.model

import com.example.trade.domain.enums.TimeFrame

data class PriceSeries(
    val pair: CurrencyPair,
    val timeFrame: TimeFrame,
    val candles: List<Candle>
)
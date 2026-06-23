package com.example.trade.domain.model

import com.example.trade.domain.enums.TimeFrame

data class InstrumentSeries(
    val pair: CurrencyPair,
    val series: Map<TimeFrame, PriceSeries>
)
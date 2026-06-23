package com.example.trade.domain.model

object SupportedCurrencyPairs {

    val EUR_USD = CurrencyPair("EUR", "USD")
    val GBP_USD = CurrencyPair("GBP", "USD")
    val USD_JPY = CurrencyPair("USD", "JPY")
    val USD_CHF = CurrencyPair("USD", "CHF")
    val AUD_USD = CurrencyPair("AUD", "USD")
    val NZD_USD = CurrencyPair("NZD", "USD")

    val ALL = listOf(
        EUR_USD,
        GBP_USD,
        USD_JPY,
        USD_CHF,
        AUD_USD,
        NZD_USD
    )
}
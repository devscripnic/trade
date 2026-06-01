package com.example.trade.di

import com.example.trade.data.local.MarketDataLocalDSImpl
import com.example.trade.data.local.contract.MarketDataLocalDS
import com.example.trade.data.remote.MarketDataRemoteDSImpl
import com.example.trade.data.remote.contract.MarketDataRemoteDS
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class DataResourceModule {
    @Binds
    abstract fun bindMarketDataRemoteDS(
        impl: MarketDataRemoteDSImpl
    ): MarketDataRemoteDS

    @Binds
    abstract fun bindMarketDataLocalDS(
        impl: MarketDataLocalDSImpl
    ): MarketDataLocalDS
}
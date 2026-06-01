package com.example.trade.di

import com.example.trade.data.repository.MarkerDataDSRepository
import com.example.trade.domain.repository.MarketDataRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds
    @Singleton
    abstract fun bindMarketDataRepository(impl: MarkerDataDSRepository): MarketDataRepository
}


package com.chicagojoker.pawrtner.data.di

import com.chicagojoker.pawrtner.data.repositoryimpl.DogsRepositoryImpl
import com.chicagojoker.pawrtner.domain.repository.DogsRepository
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
    abstract fun bindDogsRepository(
        impl: DogsRepositoryImpl
    ): DogsRepository
}

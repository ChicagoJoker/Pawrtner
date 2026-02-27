package com.chicagojoker.pawrtner.data.di

import com.chicagojoker.pawrtner.BuildConfig
import com.chicagojoker.pawrtner.data.remote.api.DogsApi
import com.chicagojoker.pawrtner.data.remote.interceptor.ApiKeyInterceptor
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    @Provides @Singleton
    fun okHttp(apiKey: ApiKeyInterceptor): OkHttpClient =
        OkHttpClient.Builder()
            .addInterceptor(apiKey)
            .addInterceptor(HttpLoggingInterceptor().apply {
                level = if (BuildConfig.DEBUG) HttpLoggingInterceptor.Level.BODY
                else HttpLoggingInterceptor.Level.NONE
            })
            .build()

    @Provides @Singleton
    fun retrofit(ok: OkHttpClient): Retrofit =
        Retrofit.Builder()
            .baseUrl(BuildConfig.DOGS_BASE_URL)   // "https://api.api-ninjas.com/v1/"
            .client(ok)
            .addConverterFactory(GsonConverterFactory.create())
            .build()

    @Provides
    fun dogsApi(retrofit: Retrofit): DogsApi = retrofit.create(DogsApi::class.java)
}

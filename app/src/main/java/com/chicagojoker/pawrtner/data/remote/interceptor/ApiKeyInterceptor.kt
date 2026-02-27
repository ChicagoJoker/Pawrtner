package com.chicagojoker.pawrtner.data.remote.interceptor

import com.chicagojoker.pawrtner.BuildConfig
import okhttp3.Interceptor
import okhttp3.Response
import javax.inject.Inject

class ApiKeyInterceptor @Inject constructor() : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        val req = chain.request().newBuilder()
            .addHeader("X-Api-Key", BuildConfig.DOGS_API_KEY)
            .build()
        return chain.proceed(req)
    }
}
package com.example.newsandroid.data.api

import android.util.Log
import okhttp3.Interceptor
import okhttp3.OkHttpClient
import okhttp3.Response
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.io.IOException
import java.net.SocketTimeoutException
import java.util.concurrent.TimeUnit

private class RetryInterceptor(private val maxRetries: Int = 3) : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        val request = chain.request()
        var lastException: IOException? = null

        for (attempt in 0..maxRetries) {
            try {
                if (attempt > 0) {
                    Log.w("RetryInterceptor", "Retry attempt $attempt for ${request.url}")
                }
                return chain.proceed(request)
            } catch (e: SocketTimeoutException) {
                lastException = e
                Log.w("RetryInterceptor", "Timeout on attempt $attempt for ${request.url}", e)
            } catch (e: IOException) {
                lastException = e
                Log.w("RetryInterceptor", "IOException on attempt $attempt for ${request.url}", e)
            }
        }
        throw lastException ?: IOException("Unknown network error during request")
    }
}

object RetrofitInstance {
    private const val BASE_URL = "https://content.guardianapis.com/"

    private val client = OkHttpClient.Builder()
        .connectTimeout(10, TimeUnit.SECONDS)
        .readTimeout(3, TimeUnit.SECONDS) 
        .writeTimeout(10, TimeUnit.SECONDS)
        .addInterceptor(RetryInterceptor(maxRetries = 3))
        .addInterceptor(HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        })
        .build()

    val api: GuardianApi by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(GuardianApi::class.java)
    }
}

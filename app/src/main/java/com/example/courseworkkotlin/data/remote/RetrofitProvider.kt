package com.example.courseworkkotlin.data.remote

import com.example.courseworkkotlin.BuildConfig
import com.example.courseworkkotlin.data.remote.api.CityApiService
import com.example.courseworkkotlin.data.remote.api.WeatherApiService
import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit

object RetrofitProvider {

    private val json = Json {
        ignoreUnknownKeys = true
        coerceInputValues = true
    }

    private val loggingInterceptor = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BODY
    }

    private val cityClient = OkHttpClient.Builder()
        .addInterceptor { chain ->
            val request = chain.request()
                .newBuilder()
                .addHeader("X-Api-Key", BuildConfig.API_NINJAS_KEY)
                .build()
            chain.proceed(request)
        }
        .addInterceptor(loggingInterceptor)
        .build()

    private val weatherClient = OkHttpClient.Builder()
        .addInterceptor(loggingInterceptor)
        .build()

    private val contentType = "application/json".toMediaType()

    private val cityRetrofit = Retrofit.Builder()
        .baseUrl("https://api.api-ninjas.com/v1/")
        .client(cityClient)
        .addConverterFactory(json.asConverterFactory(contentType))
        .build()

    private val weatherRetrofit = Retrofit.Builder()
        .baseUrl("https://api.open-meteo.com/v1/")
        .client(weatherClient)
        .addConverterFactory(json.asConverterFactory(contentType))
        .build()

    val cityApiService: CityApiService = cityRetrofit.create(CityApiService::class.java)
    val weatherApiService: WeatherApiService = weatherRetrofit.create(WeatherApiService::class.java)
}

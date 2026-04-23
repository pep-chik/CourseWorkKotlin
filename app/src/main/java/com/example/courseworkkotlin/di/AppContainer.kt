package com.example.courseworkkotlin.di

import com.example.courseworkkotlin.data.remote.RetrofitProvider
import com.example.courseworkkotlin.data.repository.WeatherRepository
import com.example.courseworkkotlin.data.repository.WeatherRepositoryImpl

class AppContainer {
    val weatherRepository: WeatherRepository by lazy {
        WeatherRepositoryImpl(
            cityApiService = RetrofitProvider.cityApiService,
            weatherApiService = RetrofitProvider.weatherApiService
        )
    }
}

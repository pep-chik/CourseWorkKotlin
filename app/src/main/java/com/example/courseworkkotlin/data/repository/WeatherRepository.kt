package com.example.courseworkkotlin.data.repository

import com.example.courseworkkotlin.data.model.CityWeather

interface WeatherRepository {
    suspend fun loadWeather(cityName: String): Result<CityWeather>
}

package com.example.courseworkkotlin.data.model

data class CityWeather(
    val cityName: String,
    val latitude: Double,
    val longitude: Double,
    val currentTemperature: Double,
    val hourlyForecast: List<HourForecast>
)

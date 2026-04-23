package com.example.courseworkkotlin.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class WeatherDto(
    val latitude: Double,
    val longitude: Double,
    @SerialName("current")
    val current: CurrentWeatherDto? = null,
    @SerialName("hourly")
    val hourly: HourlyWeatherDto
)

@Serializable
data class CurrentWeatherDto(
    val time: String,
    @SerialName("temperature_2m")
    val temperature: Double
)

@Serializable
data class HourlyWeatherDto(
    val time: List<String>,
    @SerialName("temperature_2m")
    val temperatures: List<Double>
)

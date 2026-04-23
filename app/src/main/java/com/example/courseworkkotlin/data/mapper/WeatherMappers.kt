package com.example.courseworkkotlin.data.mapper

import com.example.courseworkkotlin.data.model.CityWeather
import com.example.courseworkkotlin.data.model.HourForecast
import com.example.courseworkkotlin.data.remote.dto.CityDto
import com.example.courseworkkotlin.data.remote.dto.WeatherDto

fun WeatherDto.toHourForecast(): List<HourForecast> {
    return hourly.time.mapIndexed { index, value ->
        HourForecast(
            time = value.replace("T", " "),
            temperature = hourly.temperatures.getOrElse(index) { 0.0 }
        )
    }
}

fun CityDto.toCityWeather(weatherDto: WeatherDto): CityWeather {
    return CityWeather(
        cityName = name,
        latitude = latitude,
        longitude = longitude,
        currentTemperature = weatherDto.current?.temperature
            ?: weatherDto.hourly.temperatures.firstOrNull()
            ?: 0.0,
        hourlyForecast = weatherDto.toHourForecast()
    )
}

package com.example.courseworkkotlin.data.repository

import com.example.courseworkkotlin.data.mapper.toCityWeather
import com.example.courseworkkotlin.data.model.CityWeather
import com.example.courseworkkotlin.data.remote.api.CityApiService
import com.example.courseworkkotlin.data.remote.api.WeatherApiService
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class WeatherRepositoryImpl(
    private val cityApiService: CityApiService,
    private val weatherApiService: WeatherApiService
) : WeatherRepository {

    override suspend fun loadWeather(cityName: String): Result<CityWeather> {
        return withContext(Dispatchers.IO) {
            runCatching {
                require(cityName.isNotBlank()) {
                    "Название города не может быть пустым"
                }

                val city = cityApiService.getCitiesByName(cityName).firstOrNull()
                    ?: error("Город не найден")

                val weather = weatherApiService.getForecast(
                    latitude = city.latitude,
                    longitude = city.longitude
                )

                city.toCityWeather(weather)
            }
        }
    }
}

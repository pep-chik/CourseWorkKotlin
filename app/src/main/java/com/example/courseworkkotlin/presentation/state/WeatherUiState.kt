package com.example.courseworkkotlin.presentation.state

import com.example.courseworkkotlin.data.model.CityWeather

data class WeatherUiState(
    val isLoading: Boolean = false,
    val selectedCityTitle: String = "",
    val weather: CityWeather? = null,
    val errorMessage: String? = null
)

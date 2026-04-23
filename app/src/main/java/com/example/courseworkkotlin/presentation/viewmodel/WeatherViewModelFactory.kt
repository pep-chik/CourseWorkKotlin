package com.example.courseworkkotlin.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.courseworkkotlin.data.repository.WeatherRepository

class WeatherViewModelFactory(
    private val repositoryProvider: () -> WeatherRepository
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(WeatherViewModel::class.java)) {
            return WeatherViewModel(repositoryProvider) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}

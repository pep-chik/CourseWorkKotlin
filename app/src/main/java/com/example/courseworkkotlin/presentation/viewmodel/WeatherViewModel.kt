package com.example.courseworkkotlin.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.courseworkkotlin.data.repository.WeatherRepository
import com.example.courseworkkotlin.presentation.model.CityOption
import com.example.courseworkkotlin.presentation.state.WeatherUiState
import kotlin.LazyThreadSafetyMode
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class WeatherViewModel(
    repositoryProvider: () -> WeatherRepository
) : ViewModel() {

    private val repository by lazy(LazyThreadSafetyMode.NONE) {
        repositoryProvider()
    }

    private val _uiState = MutableStateFlow(WeatherUiState())
    val uiState: StateFlow<WeatherUiState> = _uiState.asStateFlow()

    fun loadWeather(city: CityOption) {
        viewModelScope.launch {
            _uiState.update {
                it.copy(
                    isLoading = true,
                    selectedCityTitle = city.title,
                    errorMessage = null
                )
            }

            repository.loadWeather(city.query)
                .onSuccess { weather ->
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            weather = weather.copy(cityName = city.title),
                            errorMessage = null
                        )
                    }
                }
                .onFailure { error ->
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            weather = null,
                            errorMessage = error.message ?: "Неизвестная ошибка"
                        )
                    }
                }
        }
    }
}

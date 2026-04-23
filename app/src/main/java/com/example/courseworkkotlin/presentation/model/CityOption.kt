package com.example.courseworkkotlin.presentation.model

data class CityOption(
    val title: String,
    val query: String
)

object CityOptions {
    val items = listOf(
        CityOption("Москва", "Moscow"),
        CityOption("Санкт-Петербург", "Saint Petersburg"),
        CityOption("Казань", "Kazan"),
        CityOption("Новосибирск", "Novosibirsk"),
        CityOption("Екатеринбург", "Yekaterinburg"),
        CityOption("Сочи", "Sochi"),
        CityOption("Калининград", "Kaliningrad"),
        CityOption("Владивосток", "Vladivostok")
    )
}

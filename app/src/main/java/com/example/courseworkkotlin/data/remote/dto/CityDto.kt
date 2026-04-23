package com.example.courseworkkotlin.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class CityDto(
    val name: String,
    val latitude: Double,
    val longitude: Double,
    val country: String,
    val state: String? = null
)

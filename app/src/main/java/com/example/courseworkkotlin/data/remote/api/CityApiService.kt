package com.example.courseworkkotlin.data.remote.api

import com.example.courseworkkotlin.data.remote.dto.CityDto
import retrofit2.http.GET
import retrofit2.http.Query

interface CityApiService {
    @GET("city")
    suspend fun getCitiesByName(
        @Query("name") cityName: String
    ): List<CityDto>
}

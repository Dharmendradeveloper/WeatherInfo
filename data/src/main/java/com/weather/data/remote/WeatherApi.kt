package com.weather.data.remote

import retrofit2.http.GET
import retrofit2.http.Query

interface WeatherApi {
    // Constant parameters go in the path, so the request matches your URL exactly.
    @GET("v1/forecast?hourly=rain&current=is_day")
    suspend fun getForecast(
        @Query("latitude") latitude: Double,
        @Query("longitude") longitude: Double
    ): ForecastResponseDto
}

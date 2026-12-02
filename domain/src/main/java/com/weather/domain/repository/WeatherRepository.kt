package com.weather.domain.repository

import com.weather.domain.model.Coordinates
import com.weather.domain.model.WeatherForecast

interface WeatherRepository {
    suspend fun getForecast(location: Coordinates): Result<WeatherForecast>
}
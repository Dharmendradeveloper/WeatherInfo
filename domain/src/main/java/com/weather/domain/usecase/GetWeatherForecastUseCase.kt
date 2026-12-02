package com.weather.domain.usecase

import com.weather.domain.model.Coordinates
import com.weather.domain.model.WeatherForecast
import com.weather.domain.repository.WeatherRepository
import javax.inject.Inject

class GetWeatherForecastUseCase @Inject constructor(
    private val repository: WeatherRepository
) {
    suspend operator fun invoke(latitude: Double, longitude: Double): Result<WeatherForecast> {
        if (latitude !in -90.0..90.0) {
            return Result.failure(IllegalArgumentException("Latitude must be between -90 and 90"))
        }
        if (longitude !in -180.0..180.0) {
            return Result.failure(IllegalArgumentException("Longitude must be between -180 and 180"))
        }
        return repository.getForecast(Coordinates(latitude, longitude))
    }
}

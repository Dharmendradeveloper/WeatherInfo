package com.weather.data.repository

import android.os.Build
import androidx.annotation.RequiresApi
import com.weather.data.mapper.toDomain
import com.weather.data.remote.WeatherApi
import com.weather.domain.model.Coordinates
import com.weather.domain.model.WeatherForecast
import com.weather.domain.repository.WeatherRepository
import javax.inject.Inject

class WeatherRepositoryImpl @Inject constructor(
    private val api: WeatherApi
) : WeatherRepository {
    @RequiresApi(Build.VERSION_CODES.O)
    override suspend fun getForecast(location: Coordinates): Result<WeatherForecast> =
        runCatching {
            api.getForecast(location.latitude, location.longitude).toDomain()
        }
}

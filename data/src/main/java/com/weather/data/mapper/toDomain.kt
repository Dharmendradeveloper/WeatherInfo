package com.weather.data.mapper

import android.os.Build
import androidx.annotation.RequiresApi
import com.weather.data.remote.ForecastResponseDto
import com.weather.domain.model.Coordinates
import com.weather.domain.model.HourlyRain
import com.weather.domain.model.WeatherForecast
import java.time.LocalDateTime

@RequiresApi(Build.VERSION_CODES.O)
fun ForecastResponseDto.toDomain(): WeatherForecast = WeatherForecast(
    location = Coordinates(latitude = latitude, longitude = longitude),
    currentTime = LocalDateTime.parse(current.time),
    isDay = current.isDay == 1,
    hourlyRain = hourly.time.zip(hourly.rain) { time, rain ->
        HourlyRain(time = LocalDateTime.parse(time), rainMm = rain ?: 0.0)
    }
)

package com.weather.data.remote

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ForecastResponseDto(
    val latitude: Double,
    val longitude: Double,
    val current: CurrentDto,
    val hourly: HourlyDto
)

@Serializable
data class CurrentDto(
    val time: String,
    @SerialName("is_day") val isDay: Int   // 1 = day, 0 = night
)

@Serializable
data class HourlyDto(
    val time: List<String>,
    val rain: List<Double?>   // same size as time; null treated as 0.0
)

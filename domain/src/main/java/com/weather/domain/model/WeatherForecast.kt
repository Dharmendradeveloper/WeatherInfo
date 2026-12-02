package com.weather.domain.model

import java.time.LocalDateTime
import java.time.temporal.ChronoUnit

data class HourlyRain(val time: LocalDateTime, val rainMm: Double)

data class WeatherForecast(
    val location: Coordinates,
    val currentTime: LocalDateTime,
    val isDay: Boolean,
    val hourlyRain: List<HourlyRain>
) {
    /** True if the forecast shows rain in the hour that contains [currentTime]. */
    fun isRainingThisHour(): Boolean {
        val hour = currentTime.truncatedTo(ChronoUnit.HOURS)
        return hourlyRain.any { it.time == hour && it.rainMm > 0.0 }
    }

    /** The first hour after the current hour with measurable rain, or null if none. */
    fun nextRainHour(): HourlyRain? {
        val hour = currentTime.truncatedTo(ChronoUnit.HOURS)
        return hourlyRain.firstOrNull { it.time > hour && it.rainMm > 0.0 }
    }
}

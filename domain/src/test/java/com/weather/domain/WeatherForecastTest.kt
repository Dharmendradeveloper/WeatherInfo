package com.weather.domain

import com.weather.domain.model.Coordinates
import com.weather.domain.model.HourlyRain
import com.weather.domain.model.WeatherForecast
import org.junit.Assert.assertEquals
import org.junit.Test
import java.time.LocalDateTime

class WeatherForecastTest {
    @Test
    fun `next rain hour skips the current hour`() {
        val forecast = WeatherForecast(
            location = Coordinates(90.0, 100.0),
            currentTime = LocalDateTime.of(2026, 11, 25, 9, 30),
            isDay = false,
            hourlyRain = listOf(
                HourlyRain(LocalDateTime.of(2026, 11, 25, 9, 0), 0.5),
                HourlyRain(LocalDateTime.of(2026, 11, 25, 10, 0), 0.0),
                HourlyRain(LocalDateTime.of(2026, 11, 25, 11, 0), 1.2),
            )
        )
        assertEquals(LocalDateTime.of(2026, 11, 25, 11, 0), forecast.nextRainHour()?.time)
    }
}

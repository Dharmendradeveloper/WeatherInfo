package com.weather.presenter

sealed interface WeatherUiState {
    data object Loading : WeatherUiState
    data class Success(val weather: WeatherUi) : WeatherUiState
    data class Error(val message: String) : WeatherUiState
}

data class WeatherUi(
    val coordinatesLabel: String,
    val daytime: Boolean,
    val rainingNow: Boolean,
    val nextRainText: String
)

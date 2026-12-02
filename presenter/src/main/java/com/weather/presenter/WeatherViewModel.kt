package com.weather.presenter

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.weather.domain.model.WeatherForecast
import com.weather.domain.usecase.GetWeatherForecastUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.time.format.DateTimeFormatter
import javax.inject.Inject

@RequiresApi(Build.VERSION_CODES.O)
@HiltViewModel
class WeatherViewModel @Inject constructor(
    private val getWeatherForecast: GetWeatherForecastUseCase
) : ViewModel() {

    // Hardcoded for this example. Later these would come from device location or a search screen.
    private val latitude = 90.0
    private val longitude = 100.0

    private val _state = MutableStateFlow<WeatherUiState>(WeatherUiState.Loading)
    val state: StateFlow<WeatherUiState> = _state.asStateFlow()

    init {
        refresh()
    }

    @RequiresApi(Build.VERSION_CODES.O)
    fun refresh() {
        viewModelScope.launch {
            _state.value = WeatherUiState.Loading
            getWeatherForecast(latitude, longitude)
                .onSuccess { _state.value = WeatherUiState.Success(it.toUi()) }
                .onFailure { _state.value = WeatherUiState.Error(it.message ?: "Could not load weather") }
        }
    }
}

@RequiresApi(Build.VERSION_CODES.O)
private val hourFormat = DateTimeFormatter.ofPattern("HH:mm")

@RequiresApi(Build.VERSION_CODES.O)
private fun WeatherForecast.toUi(): WeatherUi {
    val next = nextRainHour()
    return WeatherUi(
        coordinatesLabel = "%.2f, %.2f".format(location.latitude, location.longitude),
        daytime = isDay,
        rainingNow = isRainingThisHour(),
        nextRainText = if (next == null) {
            "No rain in the forecast period"
        } else {
            "Rain expected at ${next.time.format(hourFormat)} (${"%.1f".format(next.rainMm)} mm)"
        }
    )
}

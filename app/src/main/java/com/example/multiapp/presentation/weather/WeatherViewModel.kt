package com.example.multiapp.presentation.weather

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.multiapp.domain.usecase.GetWeatherUseCase
import com.example.multiapp.domain.usecase.WeatherData
import kotlinx.coroutines.launch

sealed class WeatherUiState {
    object Loading : WeatherUiState()
    data class Success(val weatherData: WeatherData) : WeatherUiState()
    data class Error(val message: String) : WeatherUiState()
}

class WeatherViewModel(private val getWeatherUseCase: GetWeatherUseCase) : ViewModel() {

    private val _uiState = MutableLiveData<WeatherUiState>()
    val uiState: LiveData<WeatherUiState> = _uiState

    fun loadWeather() {
        viewModelScope.launch {
            _uiState.postValue(WeatherUiState.Loading)
            // Moscow coordinates
            val result = getWeatherUseCase(55.7558, 37.6176)
            result.fold(
                onSuccess = { _uiState.postValue(WeatherUiState.Success(it)) },
                onFailure = { _uiState.postValue(WeatherUiState.Error(it.message ?: "Unknown error")) }
            )
        }
    }
}
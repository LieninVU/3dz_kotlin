package com.example.multiapp.data.network.dto

import com.google.gson.annotations.SerializedName

data class WeatherResponseDto(
    @SerializedName("current_weather") val currentWeather: CurrentWeatherDto
)

data class CurrentWeatherDto(
    @SerializedName("temperature") val temperature: Double,
    @SerializedName("windspeed") val windspeed: Double,
    @SerializedName("weathercode") val weatherCode: Int
)

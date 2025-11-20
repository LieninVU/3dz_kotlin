package com.example.multiapp.domain.repository

import com.example.multiapp.data.network.dto.WeatherResponseDto

interface WeatherRepository {
    suspend fun getWeather(latitude: Double, longitude: Double): WeatherResponseDto
}

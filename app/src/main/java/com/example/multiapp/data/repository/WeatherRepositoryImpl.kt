package com.example.multiapp.data.repository

import com.example.multiapp.data.network.WeatherApiService
import com.example.multiapp.data.network.dto.WeatherResponseDto
import com.example.multiapp.domain.repository.WeatherRepository

class WeatherRepositoryImpl(private val weatherApiService: WeatherApiService) : WeatherRepository {
    override suspend fun getWeather(latitude: Double, longitude: Double): WeatherResponseDto {
        return weatherApiService.getWeather(latitude, longitude)
    }
}

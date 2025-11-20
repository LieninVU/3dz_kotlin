package com.example.multiapp.domain.usecase

import com.example.multiapp.domain.repository.WeatherRepository
import com.example.multiapp.data.network.dto.CurrentWeatherDto

data class WeatherData(
    val temperature: Double,
    val windspeed: Double,
    val description: String
)

class GetWeatherUseCase(private val weatherRepository: WeatherRepository) {

    suspend operator fun invoke(latitude: Double, longitude: Double): Result<WeatherData> {
        return try {
            val response = weatherRepository.getWeather(latitude, longitude)
            val weatherData = WeatherData(
                temperature = response.currentWeather.temperature,
                windspeed = response.currentWeather.windspeed,
                description = mapWeatherCodeToDescription(response.currentWeather.weatherCode)
            )
            Result.success(weatherData)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    private fun mapWeatherCodeToDescription(code: Int): String {
        return when (code) {
            0 -> "Clear sky"
            1, 2, 3 -> "Mainly clear, partly cloudy, and overcast"
            45, 48 -> "Fog and depositing rime fog"
            51, 53, 55 -> "Drizzle: Light, moderate, and dense intensity"
            56, 57 -> "Freezing Drizzle: Light and dense intensity"
            61, 63, 65 -> "Rain: Slight, moderate and heavy intensity"
            66, 67 -> "Freezing Rain: Light and heavy intensity"
            71, 73, 75 -> "Snow fall: Slight, moderate, and heavy intensity"
            77 -> "Snow grains"
            80, 81, 82 -> "Rain showers: Slight, moderate, and violent"
            85, 86 -> "Snow showers slight and heavy"
            95 -> "Thunderstorm: Slight or moderate"
            96, 99 -> "Thunderstorm with slight and heavy hail"
            else -> "Unknown weather code"
        }
    }
}

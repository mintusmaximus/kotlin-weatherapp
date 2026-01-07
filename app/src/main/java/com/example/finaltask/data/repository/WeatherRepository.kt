package com.example.finaltask.data.repository

import com.example.finaltask.data.api.RetrofitInstance
import com.example.finaltask.data.model.WeatherResponse

class WeatherRepository {
    private val api = RetrofitInstance.weatherApi

    suspend fun getWeather(cityName: String): Result<WeatherResponse> {
        return try {
            val response = api.getWeather(cityName)
            Result.success(response)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}

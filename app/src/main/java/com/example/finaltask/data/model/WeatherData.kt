package com.example.finaltask.data.model

import com.google.gson.annotations.SerializedName

data class WeatherResponse(
    @SerializedName("name")
    val cityName: String,
    @SerializedName("main")
    val main: MainWeatherData,
    @SerializedName("weather")
    val weather: List<WeatherDescription>,
    @SerializedName("wind")
    val wind: Wind,
    @SerializedName("sys")
    val sys: Sys
)

data class MainWeatherData(
    @SerializedName("temp")
    val temperature: Double,
    @SerializedName("feels_like")
    val feelsLike: Double,
    @SerializedName("humidity")
    val humidity: Int,
)

data class WeatherDescription(
    @SerializedName("main")
    val main: String,
    @SerializedName("description")
    val description: String,
)

data class Wind(
    @SerializedName("speed")
    val speed: Double
)

data class Sys(
    @SerializedName("country")
    val country: String
)

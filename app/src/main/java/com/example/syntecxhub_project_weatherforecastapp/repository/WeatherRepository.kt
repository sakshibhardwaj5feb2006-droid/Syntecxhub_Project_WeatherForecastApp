package com.example.syntecxhub_project_weatherforecastapp.repository

import com.example.syntecxhub_project_weatherforecastapp.api.RetrofitInstance
import retrofit2.Response
import com.example.syntecxhub_project_weatherforecastapp.model.WeatherResponse

class WeatherRepository {

    suspend fun getWeather(
        city: String,
        apiKey: String
    ): Response<WeatherResponse> {

        return RetrofitInstance.api.getWeatherByCity(
            city = city,
            apiKey = apiKey
        )
    }
}
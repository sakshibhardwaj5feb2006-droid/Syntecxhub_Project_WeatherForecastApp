package com.example.syntecxhub_project_weatherforecastapp.viewmodel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.syntecxhub_project_weatherforecastapp.model.WeatherResponse
import com.example.syntecxhub_project_weatherforecastapp.repository.WeatherRepository
import kotlinx.coroutines.launch

class WeatherViewModel : ViewModel() {

    private val repository = WeatherRepository()

    val weatherData = MutableLiveData<WeatherResponse?>()
    val errorMessage = MutableLiveData<String>()

    fun fetchWeather(city: String, apiKey: String) {

        viewModelScope.launch {

            try {

                val response = repository.getWeather(city, apiKey)

                if (response.isSuccessful && response.body() != null) {
                    weatherData.postValue(response.body())
                } else {
                    errorMessage.postValue("City not found")
                }

            } catch (e: Exception) {

                errorMessage.postValue(e.message ?: "Unknown error")

            }
        }
    }
}
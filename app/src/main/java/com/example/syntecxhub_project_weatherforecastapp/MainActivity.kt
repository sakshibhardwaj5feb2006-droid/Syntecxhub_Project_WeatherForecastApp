package com.example.syntecxhub_project_weatherforecastapp

import android.os.Bundle
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.example.syntecxhub_project_weatherforecastapp.databinding.ActivityMainBinding
import com.example.syntecxhub_project_weatherforecastapp.viewmodel.WeatherViewModel

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val viewModel: WeatherViewModel by viewModels()

    // Replace with your own API key
    private val apiKey = "ff0182afb3b9e944b5e526be840969f5"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnSearch.setOnClickListener {

            val city = binding.etCity.text.toString().trim()

            if (city.isNotEmpty()) {
                viewModel.fetchWeather(city, apiKey)
            } else {
                Toast.makeText(this, "Please enter a city", Toast.LENGTH_SHORT).show()
            }
        }

        viewModel.weatherData.observe(this) { weather ->

            weather?.let {

                binding.tvCity.text = it.name
                binding.tvTemp.text = "🌡 Temperature: ${it.main.temp} °C"
                binding.tvHumidity.text = "💧 Humidity: ${it.main.humidity}%"
                binding.tvWind.text = "🌬 Wind: ${it.wind.speed} m/s"
                binding.tvDescription.text = it.weather[0].description

                val iconUrl =
                    "https://openweathermap.org/img/wn/${it.weather[0].icon}@2x.png"

                Glide.with(this)
                    .load(iconUrl)
                    .into(binding.imgWeather)
            }
        }

        viewModel.errorMessage.observe(this) {
            Toast.makeText(this, it, Toast.LENGTH_SHORT).show()
        }
    }
}
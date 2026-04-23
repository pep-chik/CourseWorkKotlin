package com.example.courseworkkotlin

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.lifecycle.ViewModelProvider
import com.example.courseworkkotlin.presentation.screen.WeatherScreen
import com.example.courseworkkotlin.presentation.viewmodel.WeatherViewModel
import com.example.courseworkkotlin.presentation.viewmodel.WeatherViewModelFactory
import com.example.courseworkkotlin.ui.theme.CourseWorkKotlinTheme

class MainActivity : ComponentActivity() {

    private lateinit var viewModel: WeatherViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val factory = WeatherViewModelFactory {
            (application as CourseWorkApplication).container.weatherRepository
        }
        viewModel = ViewModelProvider(this, factory)[WeatherViewModel::class.java]

        setContent {
            CourseWorkKotlinTheme {
                Surface(
                    color = MaterialTheme.colorScheme.background
                ) {
                    WeatherScreen(viewModel = viewModel)
                }
            }
        }
    }
}

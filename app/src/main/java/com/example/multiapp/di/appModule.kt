package com.example.multiapp.di

import com.example.multiapp.presentation.calculator.CalculatorViewModel
import com.example.multiapp.presentation.login.LoginViewModel
import com.example.multiapp.presentation.register.RegisterViewModel
import com.example.multiapp.presentation.weather.WeatherViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val appModule = module {
    viewModel { LoginViewModel(get()) }
    viewModel { RegisterViewModel(get()) }
    viewModel { CalculatorViewModel() }
    viewModel { WeatherViewModel(get()) }
}

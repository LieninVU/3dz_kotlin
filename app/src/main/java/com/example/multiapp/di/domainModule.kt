package com.example.multiapp.di

import com.example.multiapp.domain.usecase.GetWeatherUseCase
import com.example.multiapp.domain.usecase.LoginUserUseCase
import com.example.multiapp.domain.usecase.RegisterUserUseCase
import org.koin.dsl.module

val domainModule = module {
    factory { RegisterUserUseCase(get()) }
    factory { LoginUserUseCase(get()) }
    factory { GetWeatherUseCase(get()) }
}

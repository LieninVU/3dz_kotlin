package com.example.multiapp.di

import androidx.room.Room
import com.example.multiapp.data.database.AppDatabase
import com.example.multiapp.data.network.WeatherApiService
import com.example.multiapp.data.repository.WeatherRepositoryImpl
import com.example.multiapp.domain.repository.WeatherRepository
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import org.koin.android.ext.koin.androidApplication
import org.koin.dsl.module
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

val dataModule = module {

    // Database
    single {
        Room.databaseBuilder(
            androidApplication(),
            AppDatabase::class.java,
            "multiapp_database"
        ).build()
    }

    single {
        get<AppDatabase>().userDao()
    }

    // Network
    single {
        HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }
    }

    single {
        OkHttpClient.Builder()
            .addInterceptor(get<HttpLoggingInterceptor>())
            .build()
    }

    single<Retrofit> {
        Retrofit.Builder()
            .baseUrl("https://api.open-meteo.com/")
            .client(get<OkHttpClient>())
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    single<WeatherApiService> {
        get<Retrofit>().create(WeatherApiService::class.java)
    }

    single<WeatherRepository> { WeatherRepositoryImpl(get()) }
}

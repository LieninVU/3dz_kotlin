package com.example.multiapp

import android.app.Application
import com.example.multiapp.di.appModule
import com.example.multiapp.di.dataModule
import com.example.multiapp.di.domainModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class MultiApp : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@MultiApp)
            modules(listOf(appModule, dataModule, domainModule))
        }
    }
}
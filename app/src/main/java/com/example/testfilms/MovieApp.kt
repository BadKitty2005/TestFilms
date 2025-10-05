package com.example.testfilms

import android.app.Application
import com.example.testfilms.DI.networkModule
import com.example.testfilms.DI.repositoryModule
import com.example.testfilms.DI.viewModelModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class MovieApp : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@MovieApp)
            modules(listOf(networkModule, repositoryModule, viewModelModule))
        }
    }
}
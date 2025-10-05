package com.example.testfilms.DI

import com.example.testfilms.data.FlmsApi
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import org.koin.dsl.module
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

private const val BASE_URL = "https://s3-eu-west-1.amazonaws.com/sequeniatesttask/"

// сетевой модуль для Koin, содержит все сетевые зависимости, чтобы не писать их отедльно
// если проще через него делаем OkHttpClient, Retrofit и FlmsApi для Koin

val networkModule = module {
    // OkHttpClient
    single {
        val logging = HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BASIC
        }
        OkHttpClient.Builder()
            .addInterceptor(logging)
            .connectTimeout(15, TimeUnit.SECONDS)
            .readTimeout(20, TimeUnit.SECONDS)
            .build()
    }
    // Retrofit
    single {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(get())
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }
    // FilmsApi
    single { get<Retrofit>().create(FlmsApi::class.java) }
}
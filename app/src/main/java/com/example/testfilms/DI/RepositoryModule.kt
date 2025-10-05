package com.example.testfilms.DI

import com.example.testfilms.data.FilmRepository
import org.koin.dsl.module

val repositoryModule = module {
    single { FilmRepository(get()) }
}
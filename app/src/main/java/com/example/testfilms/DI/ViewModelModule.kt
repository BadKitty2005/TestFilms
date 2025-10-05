package com.example.testfilms.DI

import com.example.testfilms.ui.FilmsViewModel
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module
val viewModelModule = module {

    singleOf(::FilmsViewModel)
}
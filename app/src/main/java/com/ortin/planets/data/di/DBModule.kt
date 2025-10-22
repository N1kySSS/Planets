package com.ortin.planets.data.di

import com.ortin.planets.data.room.MainDB
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

val mainDBModule = module {
    single {
        MainDB.createDB(androidContext())
    }

    single {
        get<MainDB>().apodDAO
    }
}

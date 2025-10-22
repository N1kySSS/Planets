package com.ortin.planets.domain.di

import com.ortin.planets.domain.repository.NasaRepository
import org.koin.dsl.module

val domainModule = module {
    single { NasaRepository(get(), get()) }
}

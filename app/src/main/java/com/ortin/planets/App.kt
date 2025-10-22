package com.ortin.planets

import android.app.Application
import com.ortin.planets.data.di.mainDBModule
import com.ortin.planets.data.di.networkModule
import com.ortin.planets.domain.di.domainModule
import com.ortin.planets.presentation.di.presentationModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.GlobalContext.startKoin
import org.koin.core.qualifier.named
import org.koin.dsl.module

class App: Application() {
    override fun onCreate() {
        super.onCreate()

        val apiKey = getString(R.string.API_KEY)

        startKoin {
            androidLogger()
            androidContext(this@App)

            modules(networkModule)
            modules(domainModule)
            modules(presentationModule)
            modules(mainDBModule)
            modules(
                module {
                    single(named("API_KEY")) { apiKey }
                }
            )
        }
    }
}

package com.ortin.planets.presentation.di


import com.ortin.planets.presentation.viewModel.MainScreenViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val presentationModule = module {
    viewModel<MainScreenViewModel> { MainScreenViewModel(get()) }
}

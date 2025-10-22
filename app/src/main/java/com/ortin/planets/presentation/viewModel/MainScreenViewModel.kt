package com.ortin.planets.presentation.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.cachedIn
import com.ortin.planets.domain.repository.NasaRepository
import com.ortin.planets.presentation.components.ApodPagingSource
import com.ortin.planets.presentation.components.ApodPagingSourceTest

class MainScreenViewModel(private val repository: NasaRepository): ViewModel() {
    val apodFlow = Pager(
        PagingConfig(
            pageSize = 10,
            initialLoadSize = 10,
            enablePlaceholders = false
        )
    ) {
        ApodPagingSource( /* Для тестов использовал ApodPagingSourceTest */
            repository = repository,
            pageSize = 10
        )
    }.flow.cachedIn(viewModelScope)
}

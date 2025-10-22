package com.ortin.planets.presentation.components

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.ortin.planets.domain.models.ApodItemModel
import com.ortin.planets.domain.repository.NasaRepository

class ApodPagingSource(
    private val repository: NasaRepository,
    private val pageSize: Int
) : PagingSource<Int, ApodItemModel>() {

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, ApodItemModel> {
        val page = params.key ?: 0
        val pageSize = pageSize

        return try {
            val items = repository.getApodList(page, pageSize)

            LoadResult.Page(
                data = items,
                prevKey = if (page == 0) null else page - 1,
                nextKey = if (items.isEmpty()) null else page + 1
            )
        } catch (e: Exception) {
            LoadResult.Error(e)
        }
    }

    override fun getRefreshKey(state: PagingState<Int, ApodItemModel>): Int? = null
}

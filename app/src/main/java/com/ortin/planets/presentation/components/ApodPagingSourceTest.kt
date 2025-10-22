package com.ortin.planets.presentation.components

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.ortin.planets.domain.models.ApodItemModel
import com.ortin.planets.domain.repository.NasaRepository

class ApodPagingSourceTest(
    private val repository: NasaRepository,
    private val pageSize: Int
) : PagingSource<Int, ApodItemModel>() {

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, ApodItemModel> {
        val page = params.key ?: 1
        return try {
            val items = repository.getApodListPage(page, pageSize)

            LoadResult.Page(
                data = items,
                prevKey = if (page > 1) page - 1 else null,
                nextKey = if (items.isNotEmpty()) page + 1 else null
            )
        } catch (e: Exception) {
            LoadResult.Error(e)
        }
    }

    override fun getRefreshKey(state: PagingState<Int, ApodItemModel>): Int? {
        return state.anchorPosition?.let { anchor ->
            val page = state.closestPageToPosition(anchor)
            page?.prevKey?.plus(1) ?: page?.nextKey?.minus(1)
        }
    }
}

package com.ortin.planets.domain.repository

import android.util.Log
import com.ortin.planets.data.network.api.NasaApi
import com.ortin.planets.data.network.dto.toModel
import com.ortin.planets.data.room.dao.ApodDAO
import com.ortin.planets.data.room.entity.ApodEntity
import com.ortin.planets.data.room.entity.toModel
import com.ortin.planets.domain.models.ApodItemModel

class NasaRepository(
    private val api: NasaApi,
    private val apodDAO: ApodDAO
) {
    suspend fun getApodList(page: Int, pageSize: Int): List<ApodItemModel> {
        val offset = page * pageSize

        return try {
            val result = api.getApodList(pageSize)

            result.fold(
                onSuccess = { list ->
                    apodDAO.insertApods(list.map {
                        ApodEntity(
                            title = it.title,
                            explanation = it.explanation,
                            url = it.url,
                            date = it.date,
                            mediaType = it.media_type
                        )
                    })

                    list.map { it.toModel() }
                },
                onFailure = {
                    Log.e("NasaRepository", "Ошибка API, загружаем из кэша", it)
                    apodDAO.getApodPage(pageSize, offset).map { it.toModel() }
                }
            )
        } catch (e: Exception) {
            apodDAO.getApodPage(pageSize, offset).map { it.toModel() }
        }
    }

    suspend fun getApodListPage(page: Int, pageSize: Int): List<ApodItemModel> {
        return api.getApodListFromAssetsPage(page, pageSize)
            .fold(
                onSuccess = { it.map { dto -> dto.toModel() } },
                onFailure = { emptyList() }
            )
    }
}

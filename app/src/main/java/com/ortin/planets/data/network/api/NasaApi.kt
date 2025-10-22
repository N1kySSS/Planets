package com.ortin.planets.data.network.api

import android.content.Context
import com.ortin.planets.data.network.dto.ApodItemDTO
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.parameter
import kotlinx.serialization.json.Json

private const val BASE_URL = "https://api.nasa.gov"

class NasaApi(
    private val client: HttpClient,
    private val apiKey: String,
    private val context: Context
) {
    suspend fun getApodList(count: Int = 10): Result<List<ApodItemDTO>> = runCatching {
        client.get("$BASE_URL/planetary/apod") {
            parameter("api_key", apiKey)
            parameter("count", count)
        }.body()
    }

    suspend fun getApodListFromAssetsPage(page: Int, pageSize: Int): Result<List<ApodItemDTO>> = runCatching {
        val json = context.assets.open("apod_test.json")
            .bufferedReader()
            .use { it.readText() }

        val allItems: List<ApodItemDTO> = Json { ignoreUnknownKeys = true }.decodeFromString(json)

        val fromIndex = (page - 1) * pageSize
        val toIndex = (fromIndex + pageSize).coerceAtMost(allItems.size)

        if (fromIndex >= allItems.size) emptyList()
        else allItems.subList(fromIndex, toIndex)
    }
}

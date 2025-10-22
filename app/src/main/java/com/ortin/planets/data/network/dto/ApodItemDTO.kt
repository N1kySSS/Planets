package com.ortin.planets.data.network.dto

import com.ortin.planets.domain.models.ApodItemModel
import kotlinx.serialization.Serializable

@Serializable
data class ApodItemDTO(
    val title: String,
    val explanation: String,
    val url: String,
    val date: String,
    val media_type: String,
    val copyright: String? = null,
    val hdurl: String,
    val service_version: String
)

fun ApodItemDTO.toModel() = ApodItemModel(
    title = this.title,
    explanation = this.explanation,
    url = this.url,
    date = this.date,
    mediaType = this.media_type
)

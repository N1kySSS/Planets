package com.ortin.planets.domain.models

import kotlinx.serialization.Serializable

@Serializable
data class ApodItemModel(
    val title: String,
    val explanation: String,
    val url: String,
    val date: String,
    val mediaType: String
)

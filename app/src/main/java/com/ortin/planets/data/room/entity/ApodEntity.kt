package com.ortin.planets.data.room.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.ortin.planets.domain.models.ApodItemModel

@Entity(tableName = "apod_table")
data class ApodEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int? = null,
    val title: String,
    val explanation: String,
    val url: String,
    val date: String,
    val mediaType: String
)

fun ApodEntity.toModel() = ApodItemModel(
    title = title,
    explanation = explanation,
    url = url,
    date = date,
    mediaType = mediaType
)

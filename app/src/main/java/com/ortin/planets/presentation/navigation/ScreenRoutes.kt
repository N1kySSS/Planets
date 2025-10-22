package com.ortin.planets.presentation.navigation

import kotlinx.serialization.Serializable

object ScreenRoutes {
    const val MAIN_SCREEN = "main_screen"

    @Serializable
    data class DETAIL_SCREEN(
        val title: String,
        val explanation: String,
        val url: String,
        val date: String,
        val mediaType: String
    )
}

package com.ortin.planets.presentation.navigation

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import androidx.navigation.toRoute
import com.ortin.planets.domain.models.ApodItemModel
import com.ortin.planets.presentation.screen.DetailScreen
import com.ortin.planets.presentation.screen.MainScreen
import com.ortin.planets.presentation.ui.PlanetsTheme
import kotlin.math.exp

@Composable
fun MainNanGraph() {
    val navController = rememberNavController()

    PlanetsTheme {
        Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
            NavHost(
                navController = navController,
                startDestination = ScreenRoutes.MAIN_SCREEN,
                modifier = Modifier
                    .padding(innerPadding)
                    .fillMaxSize()
                    .background(Color.DarkGray),
            ) {
                composable(route = ScreenRoutes.MAIN_SCREEN) {
                    MainScreen(navController)
                }
                composable<ScreenRoutes.DETAIL_SCREEN> { backStackEntry ->
                    val apodItem: ScreenRoutes.DETAIL_SCREEN = backStackEntry.toRoute()
                    DetailScreen(
                        ApodItemModel(
                            title = apodItem.title,
                            explanation = apodItem.explanation,
                            url = apodItem.url,
                            date = apodItem.date,
                            mediaType = apodItem.mediaType
                        ),
                        navController
                    )
                }
            }
        }
    }
}

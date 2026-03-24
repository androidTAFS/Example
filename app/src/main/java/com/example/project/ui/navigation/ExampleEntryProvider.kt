package com.example.project.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.runtime.NavKey
import com.example.project.ui.MainViewModel
import com.example.project.ui.feature.flower_details.ProductRoute
import com.example.project.ui.feature.home.HomeRoute
import com.example.project.ui.feature.screen1.Screen1Route
import com.example.project.ui.feature.screen2.Screen2Route
import com.example.project.ui.feature.screen3.Screen3Route

@Composable
fun rememberEntryProvider(mainViewModel: MainViewModel): (NavKey) -> NavEntry<NavKey> =
    remember(mainViewModel) {
        { key ->
            NavEntry(key) {
                when (key) {
                    is Route.Home -> {
                        HomeRoute(
                            onClick = {mainViewModel.navigateTo(Route.ProductCard)}
                        )
                    }

                    is Route.Screen1 -> {
                        Screen1Route()
                    }

                    is Route.Screen2 -> {
                        Screen2Route()
                    }

                    is Route.Screen3 -> {
                        Screen3Route()
                    }

                    is Route.ProductCard -> {
                        ProductRoute(
                            onBack = {mainViewModel.goBack()}
                        )
                    }

                    else -> {

                    }
                }
            }
        }
    }
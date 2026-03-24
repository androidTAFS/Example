package com.example.project.ui.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
sealed interface Route : NavKey {

    @Serializable
    data object Home : Route

    @Serializable
    data object Screen1 : Route

    @Serializable
    data object Screen2 : Route

    @Serializable
    data object Screen3 : Route

    @Serializable
    data class FoodItem(val foodItemId: String): Route


}
package com.example.project.ui.feature.fooditem

import androidx.lifecycle.ViewModel
import com.example.project.R
import com.example.project.ui.feature.home.FoodItem
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject


data class FoodItemsUiState(
    val selectedCategory: String? = null,
    val items: List<FoodItem> = emptyList(),
    val isLoading: Boolean = false
)

@HiltViewModel
class FoodItemsViewModel @Inject constructor() : ViewModel() {
    private val _uiState = MutableStateFlow(FoodItemsUiState())
    val uiState = _uiState.asStateFlow()

    init {
        // Mock data
        _uiState.value = FoodItemsUiState(
            items = List(10) { index ->
                FoodItem(
                    id = index.toString(),
                    name = "Блюдо ${index + 1}",
                    description = "Описание вкусного блюда с лучшими ингредиентами",
                    price = 300 + (index * 50),
                    rating = 4.0f + (index % 10) / 10f,
                    deliveryTime = "${15 + index * 5} мин",
                    imageRes = R.drawable.ic_burger,
                    categoryId = (index % 5 + 1).toString()
                )
            }
        )
    }

    fun selectCategory(categoryId: String) {
        _uiState.update { it.copy(selectedCategory = categoryId) }
    }

    fun addToCart(item: FoodItem) {
    }
}

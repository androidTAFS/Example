package com.example.project.ui.feature.home

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Cake
import androidx.compose.material.icons.filled.LocalDrink
import androidx.compose.material.icons.filled.LocalPizza
import androidx.compose.material.icons.filled.LunchDining
import androidx.compose.material.icons.filled.SetMeal
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.lifecycle.ViewModel
import com.example.project.R
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

data class HomeUiState(
    val searchQuery: String = "",
    val selectedCategory: FoodCategory? = null,
    val categories: List<FoodCategory> = emptyList(),
    val popularItems: List<FoodItem> = emptyList(),
    val specialOffers: List<FoodItem> = emptyList(),
    val cartCount: Int = 0
)

data class FoodCategory(
    val id: String,
    val name: String,
    val icon: ImageVector,
    val color: Color
)

data class FoodItem(
    val id: String,
    val name: String,
    val description: String,
    val price: Int,
    val rating: Float,
    val deliveryTime: String,
    val imageRes: Int, // R.drawable.food_*
    val categoryId: String,
    val isSpecialOffer: Boolean = false,
    val discountPercent: Int? = null
)

@HiltViewModel
class HomeViewModel @Inject constructor() : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState = _uiState.asStateFlow()

    init {
        _uiState.value = HomeUiState(
            categories = listOf(
                FoodCategory("1", "Пицца", Icons.Default.LocalPizza, Color(0xFFFF6B6B)),
                FoodCategory("2", "Бургеры", Icons.Default.LunchDining, Color(0xFF4ECDC4)),
                FoodCategory("3", "Суши", Icons.Default.SetMeal, Color(0xFF45B7D1)),
                FoodCategory("4", "Десерты", Icons.Default.Cake, Color(0xFF96CEB4)),
                FoodCategory("5", "Напитки", Icons.Default.LocalDrink, Color(0xFFE1BEE7))
            ),
            popularItems = listOf(
                FoodItem("1", "Маргарита", "Классическая итальянская пицца с моцареллой", 450, 4.8f, "25 мин", R.drawable.ic_pizza, "1"),
                FoodItem("2", "Чизбургер", "Сочный бургер с говядиной и сыром", 350, 4.7f, "20 мин", R.drawable.ic_burger, "2"),
                FoodItem("3", "Филадельфия", "Роллы с лососем и сливочным сыром", 520, 4.9f, "30 мин", R.drawable.ic_sushi, "3"),
                FoodItem("4", "Тирамису", "Итальянский десерт с маскарпоне", 280, 4.6f, "15 мин", R.drawable.ic_dessert, "4")
            ),
            specialOffers = listOf(
                FoodItem("5", "Комбо Сет", "Пицца + бургер + напиток", 699, 4.9f, "35 мин", R.drawable.ic_pizza, "1", true, 20),
                FoodItem("6", "Двойной Бургер", "Два бургера по цене одного", 450, 4.8f, "25 мин", R.drawable.ic_burger, "2", true, 50)
            )
        )
    }

    fun onCategoryClick(category: FoodCategory) {
        _uiState.update {
            it.copy(selectedCategory = if (it.selectedCategory?.id == category.id) null else category)
        }
    }

    fun onFoodItemClick(item: FoodItem, navigate: () -> Unit) {
        navigate()
    }

    fun onSearchQueryChange(query: String) {
        _uiState.update { it.copy(searchQuery = query) }
    }

    fun onAddToCart(item: FoodItem) {
        _uiState.
        update { it.copy(cartCount = it.cartCount + 1) }
    }
}
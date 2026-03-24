package com.example.project.ui.feature.fooditem

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun FoodItemsRoute(
    categoryId: String? = null,
    onBackClick: () -> Unit,
    viewModel: FoodItemsViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    FoodItemsScreen(
        uiState = uiState,
        onBackClick = onBackClick,
        onItemClick = { /* Navigate to detail */ },
        onAddToCart = { viewModel.addToCart(it) },
        onCategorySelect = { viewModel.selectCategory(it) }
    )
}
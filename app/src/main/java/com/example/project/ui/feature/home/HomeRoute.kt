package com.example.project.ui.feature.home

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun HomeRoute(
    onNavigateToFoodItems: (id: String) -> Unit,
    viewModel: HomeViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    HomeScreen(
        uiState = uiState,
        onCategoryClick = { viewModel.onCategoryClick(it) },
        onFoodItemClick = { viewModel.onFoodItemClick(it, { onNavigateToFoodItems(it.categoryId) }) },
        onSearchQueryChange = { viewModel.onSearchQueryChange(it) },
        onAddToCart = { viewModel.onAddToCart(it) }
    )
}
package com.example.project.ui.feature.fooditem

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.project.ui.feature.home.FoodItem
import com.example.project.ui.feature.home.FoodItemCard
import com.example.project.ui.theme.ExampleTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FoodItemsScreen(
    uiState: FoodItemsUiState,
    onBackClick: () -> Unit,
    onItemClick: (FoodItem) -> Unit,
    onAddToCart: (FoodItem) -> Unit,
    onCategorySelect: (String) -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Все блюда") },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Назад")
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = PaddingValues(vertical = 16.dp)
        ) {
            items(uiState.items) { item ->
                FoodItemCard(
                    item = item,
                    onClick = { onItemClick(item) },
                    onAddToCart = { onAddToCart(item) }
                )
            }
        }
    }
}

@Preview(
    showBackground = true,
    name = "Food Items Screen",
    device = "id:pixel_5"
)
@Composable
fun PreviewFoodItemsScreen() {
    ExampleTheme {
        FoodItemsScreen(
            uiState = FoodItemsUiState(
                selectedCategory = "1",
                items = List(5) { index ->
                    FoodItem(
                        id = index.toString(),
                        name = "Блюдо ${index + 1}",
                        description = "Описание вкусного блюда",
                        price = 300 + (index * 50),
                        rating = 4.5f,
                        deliveryTime = "${20 + index * 5} мин",
                        imageRes = 0,
                        categoryId = "1"
                    )
                }
            ),
            onBackClick = {},
            onItemClick = {},
            onAddToCart = {},
            onCategorySelect = {}
        )
    }
}
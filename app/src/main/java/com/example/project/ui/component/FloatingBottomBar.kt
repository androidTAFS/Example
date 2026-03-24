package com.example.project.ui.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.RestaurantMenu
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material.icons.rounded.ShoppingCart
import androidx.compose.material.icons.rounded.Source
import androidx.compose.material.icons.rounded.Store
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.example.project.ui.navigation.Route

sealed class BottomNavItem(
    val route: Route,
    val title: String,
    val icon: ImageVector
) {
    object Home : BottomNavItem(Route.Home, "Меню", Icons.Rounded.RestaurantMenu)
    object Screen1 : BottomNavItem(Route.Screen1, "Заказы", Icons.Rounded.ShoppingCart)
    object Screen2 : BottomNavItem(Route.Screen2, "Поиск", Icons.Rounded.Search)
    object Screen3 : BottomNavItem(Route.Screen3, "Статус", Icons.Rounded.Store)

    companion object {
        val items = listOf(Home, Screen1, Screen2, Screen3)
    }
}

@Composable
fun FloatingBottomBar(
    currentRoute: Route?,
    onNavigate: (Route) -> Unit
) {
    Surface(
        modifier = Modifier
            .padding(horizontal = 28.dp, vertical = 24.dp)
            .height(64.dp)
            .fillMaxWidth(),
        shape = RoundedCornerShape(32.dp),
        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.90f),
        tonalElevation = 6.dp,
        shadowElevation = 10.dp
    ) {
        Row(
            modifier = Modifier.fillMaxSize(),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            BottomNavItem.items.forEach { item ->
                val isSelected = currentRoute?.let { it::class == item.route::class } ?: false

                IconButton(onClick = { onNavigate(item.route) }) {
                    Icon(
                        imageVector = item.icon,
                        contentDescription = item.title,
                        tint = if (isSelected) {
                            MaterialTheme.colorScheme.primary
                        } else {
                            MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f)
                        }
                    )
                }
            }
        }
    }
}
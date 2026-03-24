package com.example.project.ui.feature.home

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun HomeRoute(
    viewModel: HomeViewModel = hiltViewModel(),
    onClick:() -> Unit
) {
    val text by viewModel.text.collectAsStateWithLifecycle()

    HomeScreen(
        text = text,
        onClick = onClick
    )
}
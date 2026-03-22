package com.example.project.ui.feature.screen3

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun Screen3Route(
    viewModel: Screen3ViewModel = hiltViewModel()
) {
    val isActive by viewModel.isActive.collectAsStateWithLifecycle()

    Screen3(
        isActive = isActive,
        onToggle = { viewModel.onToggle() }
    )
}
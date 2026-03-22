package com.example.project.ui.feature.screen1

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun Screen1Route(
    viewModel: Screen1ViewModel = hiltViewModel()
) {
    val count by viewModel.count.collectAsStateWithLifecycle()
    val level by viewModel.level.collectAsStateWithLifecycle()

    Screen1(
        count = count,
        level = level,
        onIncrement = { viewModel.onIncrement() }
    )
}
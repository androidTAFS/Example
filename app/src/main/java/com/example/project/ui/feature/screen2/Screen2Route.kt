package com.example.project.ui.feature.screen2

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun Screen2Route(
    viewModel: Screen2ViewModel = hiltViewModel()
) {
    val inputText by viewModel.inputText.collectAsStateWithLifecycle()

    Screen2(
        inputText = inputText,
        onValueChange = { viewModel.onValueChange(it) },
        onClear = { viewModel.onClear() }
    )
}
package com.example.project.ui.feature.screen2

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class Screen2ViewModel @Inject constructor() : ViewModel() {
    private val _inputText = MutableStateFlow("")
    val inputText = _inputText.asStateFlow()

    fun onValueChange(newValue: String) {
        _inputText.value = newValue
    }

    fun onClear() {
        _inputText.value = ""
    }
}

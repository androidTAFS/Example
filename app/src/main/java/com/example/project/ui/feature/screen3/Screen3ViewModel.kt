package com.example.project.ui.feature.screen3

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class Screen3ViewModel @Inject constructor() : ViewModel() {
    private val _isActive = MutableStateFlow(false)
    val isActive = _isActive.asStateFlow()

    fun onToggle() {
        _isActive.value = !_isActive.value
    }
}
package com.example.project.ui.feature.screen1

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject


@HiltViewModel
class Screen1ViewModel @Inject constructor() : ViewModel() {
    private val _count = MutableStateFlow(0)
    val count = _count.asStateFlow()

    private val _level = MutableStateFlow("Новичок")
    val level = _level.asStateFlow()

    fun onIncrement() {
        _count.value += 1
        _level.value = when {
            _count.value > 50 -> "Мастер Кода"
            _count.value > 20 -> "Профи"
            _count.value > 10 -> "Ученик"
            else -> "Новичок"
        }
    }
}
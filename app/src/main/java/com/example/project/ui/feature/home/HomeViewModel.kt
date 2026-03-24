package com.example.project.ui.feature.home

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor() : ViewModel() {

    private val _text = MutableStateFlow("Магазин одежды \n" +
            "Стиль")
    val text = _text.asStateFlow()

    fun onClick() {
        _text.value = "Магазин одежды \n" +
                "Стиль"
    }
}
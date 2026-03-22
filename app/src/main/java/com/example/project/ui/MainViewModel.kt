package com.example.project.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation3.runtime.NavKey
import com.example.project.ui.navigation.Route
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MainViewModel
@Inject
constructor(
) : ViewModel() {
    private val _isReady = MutableStateFlow(false)
    val isReady = _isReady.asStateFlow()

    private val _backStack = mutableListOf<NavKey>()
    val backStack = MutableStateFlow<List<NavKey>>(emptyList())

    init {
        viewModelScope.launch {
            if (_backStack.isEmpty()) {
                setRoot(Route.Home)
            }
            _isReady.value = true
        }
    }

    fun navigateTo(key: NavKey) {
        val current = _backStack.toMutableList()
        current.add(key)
        updateStack(current)
    }

    fun goBack() {
        val current = _backStack.toMutableList()
        if (current.size > 1) {
            current.removeAt(current.lastIndex)
            updateStack(current)
        }
    }

    fun replaceRoot(key: NavKey) {
        updateStack(listOf(key))
    }

    private fun setRoot(key: NavKey) {
        updateStack(listOf(key))
    }

    private fun updateStack(newStack: List<NavKey>) {
        _backStack.clear()
        _backStack.addAll(newStack)
        backStack.value = newStack.toList()
    }
}
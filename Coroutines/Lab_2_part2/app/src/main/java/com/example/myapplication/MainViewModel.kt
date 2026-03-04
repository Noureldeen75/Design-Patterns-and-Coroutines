package com.example.myapplication

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class MainViewModel : ViewModel() {

    private val _stateFlowDemo = MutableStateFlow(0)
    val stateFlowDemo: StateFlow<Int> = _stateFlowDemo
    private val _sharedFlowDemo = MutableSharedFlow<String>()
    val sharedFlowDemo: SharedFlow<String> = _sharedFlowDemo


    private val allNames = listOf("Ahmed", "Mohamed", "Ali", "Youssef", "Omar", "Khaled", "Salman", "Tariq", "Sami", "Rayan", "Fatima", "Aisha", "Laila", "Salma", "Maryam", "Hajar", "Noor", "Zahra", "Yasmin")
    private val _searchResults = MutableSharedFlow<List<String>>(replay = 1)
    val searchResults: SharedFlow<List<String>> = _searchResults

    fun incrementState() {
        _stateFlowDemo.value++
    }

    fun triggerSharedFlow() {
        viewModelScope.launch {
            _sharedFlowDemo.emit("Event triggered")
        }
    }

    fun searchNames(query: String) {
        viewModelScope.launch {
            val results = if (query.isEmpty()) {
                emptyList()
            } else {
                allNames.filter { it.startsWith(query, ignoreCase = true) }
            }
            _searchResults.emit(results)
        }
    }
}
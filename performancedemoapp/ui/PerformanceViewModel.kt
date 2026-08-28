package com.example.performancedemoapp.ui

import androidx.lifecycle.ViewModel
import com.example.performancedemoapp.data.Item
import com.example.performancedemoapp.data.demoItems
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * PerformanceViewModel - Used to simulate some startup processing.
 * Baseline Profiles help optimize the execution of this class loading and processing.
 */
class PerformanceViewModel : ViewModel() {

    private val _items = MutableStateFlow<List<Item>>(emptyList())
    val items: StateFlow<List<Item>> = _items.asStateFlow()

    init {
        loadData()
    }

    private fun loadData() {
        // Simulate some initial CPU-bound work that happens on startup
        // We do this synchronously in init to affect the first frame time
        val processedList = demoItems.map { item ->
            // Simulate complex transformation
            val transformedTitle = item.title.reversed().reversed()
            val transformedDesc = item.description.uppercase().lowercase()
            item.copy(title = transformedTitle, description = transformedDesc)
        }.sortedBy { it.id }

        _items.value = processedList
    }

    fun getItem(id: Int): Item? {
        return _items.value.find { it.id == id }
    }
}

package com.practice.taskmanager.ui

import androidx.lifecycle.ViewModel
import com.practice.taskmanager.data.SampleData
import com.practice.taskmanager.data.Task
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class TaskUiState(
    val tasks: List<Task> = SampleData.tasks,
    val selectedTaskId: Int? = null
) {
    val selectedTask: Task? = tasks.find { it.id == selectedTaskId }
}

class TaskViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(TaskUiState())
    val uiState: StateFlow<TaskUiState> = _uiState.asStateFlow()

    fun selectTask(taskId: Int) {
        _uiState.update { it.copy(selectedTaskId = taskId) }
    }
}

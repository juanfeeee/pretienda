package com.juan.pretienda.viewmodel

import androidx.lifecycle.ViewModel
import com.juan.pretienda.data.models.Task
import com.juan.pretienda.data.repository.TaskRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class TaskViewModel : ViewModel() {
    private val repository = TaskRepository()
    private val _tasks = MutableStateFlow<List<Task>>(emptyList())
    val tasks: StateFlow<List<Task>> = _tasks.asStateFlow()

    init {
        loadTasks()
    }

    fun loadTasks() {
        _tasks.value = repository.getAllTasks()
    }

    fun addTask(title: String, description: String = "") {
        if (title.isNotBlank()) {
            repository.addTask(title, description)
            loadTasks()
        }
    }

    fun deleteTask(taskId: Int) {
        repository.deleteTask(taskId)
        loadTasks()
    }

    fun toggleTaskCompletion(taskId: Int) {
        repository.toggleTaskCompletion(taskId)
        loadTasks()
    }
}
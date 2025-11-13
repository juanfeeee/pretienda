package com.juan.pretienda.data.repository

import com.juan.pretienda.data.models.Task

class TaskRepository {
    private val tasks = mutableListOf<Task>()
    private var currentId = 0

    fun getAllTasks(): List<Task> {
        return tasks.toList()
    }

    fun addTask(title: String, description: String = "") {
        val newTask = Task(
            id = currentId++,
            title = title,
            description = description
        )
        tasks.add(newTask)
    }

    fun deleteTask(taskId: Int) {
        tasks.removeAll { it.id == taskId }
    }

    fun toggleTaskCompletion(taskId: Int) {
        val task = tasks.find { it.id == taskId }
        task?.let {
            val updatedTask = it.copy(isCompleted = !it.isCompleted)
            tasks[tasks.indexOf(it)] = updatedTask
        }
    }
}
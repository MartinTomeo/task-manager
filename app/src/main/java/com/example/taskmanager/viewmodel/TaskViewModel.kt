package com.example.taskmanager.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.map
import com.example.taskmanager.model.Task
import com.example.taskmanager.repository.TaskRepository

class TaskViewModel : ViewModel() {

    private val repository = TaskRepository

    val pendingTasks = repository.tasks.map { tasks ->
        tasks.filter { !it.isCompleted }
    }

    val completedTasks = repository.tasks.map { tasks ->
        tasks.filter { it.isCompleted }
    }

    fun addTask(title: String, description: String) {
        repository.addTask(title, description)
    }

    fun getTaskById(id: Int): Task? {
        return repository.getTaskById(id)
    }

    fun updateTask(task: Task) {
        repository.updateTask(task)
    }

    fun deleteTask(id: Int) {
        repository.deleteTask(id)
    }

    fun toggleTask(id: Int) {
        repository.toggleTask(id)
    }
}
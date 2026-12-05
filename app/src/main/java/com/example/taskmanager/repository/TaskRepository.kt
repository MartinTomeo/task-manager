package com.example.taskmanager.repository

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.example.taskmanager.model.Task

object TaskRepository {

    private val _tasks = MutableLiveData<List<Task>>(emptyList())
    val tasks: LiveData<List<Task>> get() = _tasks

    private var nextId = 1

    fun addTask(title: String, description: String) {
        val task = Task(nextId++, title, description)
        _tasks.value = _tasks.value.orEmpty() + task
    }

    fun getTaskById(id: Int): Task? {
        return _tasks.value.orEmpty().find { it.id == id }
    }

    fun updateTask(task: Task) {
        _tasks.value = _tasks.value.orEmpty().map {
            if (it.id == task.id) task else it
        }
    }

    fun deleteTask(id: Int) {
        _tasks.value = _tasks.value.orEmpty().filter {
            it.id != id
        }
    }

    fun toggleTask(id: Int) {
        val task = getTaskById(id) ?: return
        updateTask(task.copy(isCompleted = !task.isCompleted))
    }
}
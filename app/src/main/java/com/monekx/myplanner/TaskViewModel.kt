package com.monekx.myplanner

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class TaskViewModel : ViewModel() {
    var tasks by mutableStateOf<List<Task>>(emptyList())
    var isLoading by mutableStateOf(false)

    init {
        fetchTasks()
    }

    fun fetchTasks() {
        viewModelScope.launch {
            isLoading = true
            try {
                tasks = NetworkClient.api.getTasks()
            } catch (e: Exception) {
                e.printStackTrace()
            } finally {
                isLoading = false
            }
        }
    }

    fun addTask(title: String, description: String) {
        viewModelScope.launch {
            try {
                NetworkClient.api.createTask(Task(title = title, description = description))
                fetchTasks()
            } catch (e: Exception) { e.printStackTrace() }
        }
    }

    fun updateTask(id: Int, title: String, description: String, completed: Boolean) {
        viewModelScope.launch {
            try {
                NetworkClient.api.updateTask(id, Task(id, title, description, completed))
                fetchTasks()
            } catch (e: Exception) { e.printStackTrace() }
        }
    }

    fun toggleComplete(task: Task) {
        updateTask(task.id, task.title, task.description, !task.completed)
    }

    fun deleteTask(id: Int) {
        viewModelScope.launch {
            try {
                NetworkClient.api.deleteTask(id)
                fetchTasks()
            } catch (e: Exception) { e.printStackTrace() }
        }
    }
}
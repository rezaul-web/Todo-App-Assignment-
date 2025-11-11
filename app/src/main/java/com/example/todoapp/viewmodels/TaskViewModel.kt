package com.example.todoapp.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.todoapp.data.model.Task
import com.example.todoapp.data.repository.TaskRepository
import kotlinx.coroutines.async
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch


class TaskViewModel (private val taskRepository: TaskRepository): ViewModel() {
        private val _tasks = MutableStateFlow<List<Task>>(emptyList())
        val tasks: StateFlow<List<Task>> = _tasks

    private val _isTaskAdded = MutableStateFlow(false)
    val isTaskAdded: StateFlow<Boolean> = _isTaskAdded

    init {
        _tasks.value=taskRepository.allTasks
    }
    fun addTask(task: Task,isSucceded:(Boolean)->Unit) {

        viewModelScope.async {
         val job =taskRepository.addTask(task)
            isSucceded(job)
        }
    }




}
class TaskViewModelFactory(private val taskRepository: TaskRepository): ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if(modelClass.isAssignableFrom(TaskViewModel::class.java))
            return TaskViewModel(taskRepository) as T
        throw IllegalArgumentException("Unknown ViewModel class")

    }
}
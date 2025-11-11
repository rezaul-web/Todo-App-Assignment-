package com.example.todoapp.data.repository

import com.example.todoapp.data.model.Task

class TaskRepository() {
    val allTasks=mutableListOf<Task>()
   suspend fun addTask(task: Task): Boolean {
        allTasks.add(task)
       return true
    }
   suspend fun updateTask(updatedTask:Task):Boolean {
        val task =allTasks.find { it.id == updatedTask.id }
       if(task==null)  return false

        allTasks.remove(task)
        allTasks.add(updatedTask)
        return true
    }
   suspend fun deleteTask(task: Task) {
        allTasks.remove(task)
    }
}
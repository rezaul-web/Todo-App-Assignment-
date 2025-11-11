package com.example.todoapp.data.model

data class Task(val id: Int, val title: String, val description: String, val isCompleted: Boolean,val priority: Priority)
enum class Priority {
    LOW,MEDIUM,HIGH
}
/*
*
"id": 1,
"priority":"LOW"
* */

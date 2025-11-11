package com.example.todoapp.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.TypeConverter
import androidx.room.TypeConverters
import com.example.todoapp.data.utils.PriorityConverter

@Entity(tableName = "tasks")
@TypeConverters(PriorityConverter::class)
data class Task(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val title: String,
    val description: String = "",
    val isCompleted: Boolean = false,
    val priority: Priority = Priority.MEDIUM
)

enum class Priority {
    LOW,
    MEDIUM,
    HIGH
}


package com.example.todoapp.data.model

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.todoapp.data.utils.PriorityConverter
import com.example.todoapp.data.dao.TaskDao

@Database(entities = [Task::class], version = 2) // increment version
@TypeConverters(PriorityConverter::class)
abstract class TaskDatabase : RoomDatabase() {
    abstract fun taskDao(): TaskDao
}

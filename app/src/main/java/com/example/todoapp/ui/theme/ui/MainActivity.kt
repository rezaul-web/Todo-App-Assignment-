package com.example.todoapp.ui.theme.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.ViewModelProvider
import androidx.room.Room
import com.example.todoapp.data.model.TaskDatabase
import com.example.todoapp.data.repository.TaskRepository
import com.example.todoapp.ui.theme.TodoAppTheme
import com.example.todoapp.ui.theme.ui.screens.AddTaskDialog
import com.example.todoapp.ui.theme.ui.screens.TaskScreen
import com.example.todoapp.viewmodels.TaskViewModel
import com.example.todoapp.viewmodels.TaskViewModelFactory

class MainActivity : ComponentActivity() {
    lateinit var taskViewModel: TaskViewModel

    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val db = Room.databaseBuilder(
            applicationContext,
            TaskDatabase::class.java,
            "task_db"
        ).build()

        val repository = TaskRepository(db.taskDao())
        val factory = TaskViewModelFactory(repository)
        taskViewModel = TaskViewModel(repository)
        taskViewModel = ViewModelProvider(this, factory)[TaskViewModel::class.java]
        enableEdgeToEdge()
        setContent {
            var showAddTaskDialog by remember { mutableStateOf(false) }
            TodoAppTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    topBar = {
                        TopAppBar(
                            title = {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.Center
                                ) { Text("To-Do List", modifier = Modifier) }
                            },
                        )
                    },
                    floatingActionButton = {
                        FloatingActionButton(
                            onClick = { showAddTaskDialog = true },
                            containerColor = MaterialTheme.colorScheme.primary
                        ) {
                            Icon(Icons.Default.Add, contentDescription = "Add Task")
                        }
                    }
                ) { innerPadding ->
                    Column(modifier = Modifier.padding(innerPadding)) {
                        TaskScreen(viewModel = taskViewModel)
                    }
                    if (showAddTaskDialog) {
                        AddTaskDialog(
                            onDismiss = { showAddTaskDialog = false },
                            onAdd = { title, description ->
                                taskViewModel.addTask(title, description)
                                showAddTaskDialog = false
                            }
                        )
                    }
                }
            }
        }
    }
}


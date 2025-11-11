package com.example.todoapp.ui.theme.ui.screens

import android.widget.Toast
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.example.todoapp.data.model.Priority
import com.example.todoapp.data.model.Task
import com.example.todoapp.viewmodels.TaskViewModel
import kotlin.io.path.Path

@Composable
fun TaskScreen(taskViewModel: TaskViewModel) {
    var title by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    collectAsState

    Scaffold(
        floatingActionButton = {
            Button(onClick = {
                taskViewModel.addTask(Task(id =1,title=title, description = description, isCompleted = false,  Priority.LOW)){isSuccess->
                    if(isSuccess) {
                        Toast.makeText()
                    }

                }
            }) {
                Text(text = "Add Task")
            }
        }
    ) {paddingValues ->
        Column(modifier = Modifier.padding(paddingValues)) {

        }

    }

}
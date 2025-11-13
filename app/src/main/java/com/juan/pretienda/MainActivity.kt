package com.juan.pretienda

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import com.juan.pretienda.ui.screens.TaskListScreen
import com.juan.pretienda.ui.theme.PretiendaTheme
import com.juan.pretienda.viewmodel.TaskViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            PretiendaTheme {
                val viewModel: TaskViewModel = viewModel()
                TaskListScreen(viewModel = viewModel)
            }
        }
    }
}
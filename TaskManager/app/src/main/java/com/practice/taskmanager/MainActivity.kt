package com.practice.taskmanager

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.practice.taskmanager.ui.TaskViewModel
import com.practice.taskmanager.ui.components.TaskDetail
import com.practice.taskmanager.ui.components.TaskList
import com.practice.taskmanager.ui.theme.TaskManagerTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TaskManagerTheme {
                // TODO: Task 1 - Obtain WindowSizeClass using calculateWindowSizeClass(this)
                // val windowSize = calculateWindowSizeClass(this)

                // TODO: Task 3 - Obtain WindowLayoutInfo for foldable support
                // val layoutInfo = WindowInfoTracker.getOrCreate(this).windowLayoutInfo(this)

                TaskApp()
            }
        }
    }
}

@Composable
fun TaskApp(viewModel: TaskViewModel = viewModel()) {
    val uiState by viewModel.uiState.collectAsState()

    // TODO: Task 5 - Use NavigationSuiteScaffold for adaptive navigation
    // This will help switch between NavigationBar (phones) and NavigationRail (tablets)
    Scaffold(
        modifier = Modifier.fillMaxSize(),
    ) { innerPadding ->
        Surface(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            // TODO: Task 1 & 2 - Implement adaptive layout logic.
            // Use ListDetailPaneScaffold for larger screens to show list and detail side-by-side.
            // On compact screens, use a simple conditional to swap between TaskList and TaskDetail.

            Box(modifier = Modifier.fillMaxSize()) {
                if (uiState.selectedTask == null) {
                    TaskList(
                        tasks = uiState.tasks,
                        onTaskClick = { task -> viewModel.selectTask(task.id) }
                    )
                } else {
                    TaskDetail(task = uiState.selectedTask)
                }
            }
        }
    }
}

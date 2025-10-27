package com.example.myapplication
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.mutableStateListOf
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.myapplication.ui.theme.FieldResearchAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            FieldResearchAppTheme {
                FieldResearchApp()
            }
        }
    }
}

@Composable
fun FieldResearchApp() {
    val navController = rememberNavController()
    val tasks = remember { mutableStateListOf<String>() }

    NavHost(
        navController = navController,
        startDestination = "task_list"
    ) {
        composable("task_list") {
            TaskListScreen(
                tasks = tasks,
                onAddClick = { navController.navigate("create_task") },
                onDeleteTask = { taskToDelete ->
                    tasks.remove(taskToDelete)
                }
            )
        }
        composable("create_task") {
            CreateTaskScreen(
                onSaveClick = { newTask ->
                    tasks.add(newTask)
                    navController.popBackStack()
                },
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}
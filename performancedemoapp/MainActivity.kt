package com.example.performancedemoapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.performancedemoapp.ui.DetailScreen
import com.example.performancedemoapp.ui.ListScreen
import com.example.performancedemoapp.ui.PerformanceViewModel
import com.example.performancedemoapp.ui.theme.PerformanceDemoAppTheme

/**
 * PerformanceDemoApp - Starter Assignment Project
 *
 * Assignment Goals:
 * 1. Set Up Macrobenchmark Module.
 * 2. Measure Startup Performance (TTID, TTFD).
 * 3. Create a Baseline Profile for the Critical User Journey (CUJ).
 * 4. Apply and Verify the Baseline Profile.
 * 5. Compare Before and After Results.
 * 6. Understand Compilation Modes.
 */

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PerformanceDemoAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    PerformanceApp(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun PerformanceApp(modifier: Modifier = Modifier) {
    val navController = rememberNavController()
    val viewModel: PerformanceViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = "list",
        modifier = modifier
    ) {
        composable("list") {
            ListScreen(
                onItemClick = { itemId ->
                    navController.navigate("detail/$itemId")
                },
                viewModel = viewModel
            )
        }
        composable(
            route = "detail/{itemId}",
            arguments = listOf(navArgument("itemId") { type = NavType.IntType })
        ) { backStackEntry ->
            val itemId = backStackEntry.arguments?.getInt("itemId") ?: 0
            DetailScreen(itemId = itemId)
        }
    }
}

// TODO: Task 1 - Set Up Macrobenchmark
// Instructions: Create a new 'Benchmark' module in this project using the
// 'Benchmark' or 'Baseline Profile Generator' template in Android Studio.
// Note: This will automatically add a 'benchmark' build type to your app's build.gradle.kts.

// TODO: Task 2 - Measure Startup Performance
// Instructions: Create a startup benchmark using StartupTimingMetric.
// Record TTID (Time to Initial Display) and TTFD (Time to Full Display).

// TODO: Task 3 - Create a Baseline Profile
// Instructions: Implement the Critical User Journey (CUJ) in the Baseline Profile Generator:
// Journey: Launch App -> Open list item -> Open detail screen -> Scroll the detail screen.

// TODO: Task 4 - Apply and Verify the Baseline Profile
// Instructions: Build the app with the profile and run the benchmark again to verify improvements.

// TODO: Task 5 - Compare Before and After
// Instructions: Fill in the results table provided in the assignment document.

// TODO: Task 6 - Understand Compilation Modes
// Instructions: Run the benchmark with CompilationMode.None() and CompilationMode.Partial()
// to understand how Baseline Profiles affect execution.

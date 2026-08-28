package com.practice.taskmanager.data

data class Task(
    val id: Int,
    val title: String,
    val description: String,
    val isCompleted: Boolean = false,
    val priority: Priority = Priority.MEDIUM
)

enum class Priority {
    LOW, MEDIUM, HIGH
}

object SampleData {
    val tasks = listOf(
        Task(1, "Fix adaptive layout bug", "The list view overlaps on foldables.", priority = Priority.HIGH),
        Task(2, "Implement Glance widget", "Add a home screen widget for quick task access."),
        Task(3, "Add Wear OS support", "Build a tile for task status.", priority = Priority.LOW),
        Task(4, "Update dependencies", "Upgrade to the latest Material 3 Adaptive libraries."),
        Task(5, "Write unit tests", "Cover the ViewModel state transitions."),
        Task(6, "Design new icon", "Create a vector asset for the app icon."),
        Task(7, "Refactor navigation", "Switch to NavigationSuiteScaffold."),
        Task(8, "Optimize images", "Reduce APK size by optimizing assets.", priority = Priority.LOW),
        Task(9, "Review PRs", "Check the latest contributions from the team.", priority = Priority.HIGH),
        Task(10, "Plan next sprint", "Identify key features for the next release.")
    )
}

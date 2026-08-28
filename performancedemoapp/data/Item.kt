package com.example.performancedemoapp.data

data class Item(
    val id: Int,
    val title: String,
    val description: String,
    val longDescription: String
)

val demoItems = List(50) { i ->
    Item(
        id = i,
        title = "Item #$i",
        description = "Short description for item $i",
        longDescription = "This is a detailed description for item $i. " +
                "It contains more information that becomes visible when you navigate to the detail screen. " +
                "Scrolling this content is part of the Baseline Profile generation journey.\n\n" +
                "Repeating text to ensure scrolling is possible:\n" +
                "Lorem ipsum dolor sit amet, consectetur adipiscing elit. ".repeat(10)
    )
}

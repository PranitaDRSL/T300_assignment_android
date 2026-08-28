package com.example.performancedemoapp.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.performancedemoapp.data.demoItems

@Composable
fun DetailScreen(itemId: Int) {
    val item = demoItems.find { it.id == itemId } ?: return

    // TODO: Task 2 - reportFullyDrawn
    // You can also measure navigation performance. 
    // Consider calling reportFullyDrawn() when the detail content is ready.

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .testTag("detail_scroll_column")
            .verticalScroll(rememberScrollState())
    ) {
        Text(text = item.title, style = MaterialTheme.typography.headlineMedium)
        
        // Added some complexity to the detail screen
        repeat(5) { index ->
            Text(
                text = "Section $index",
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.padding(top = 16.dp)
            )
            Text(
                text = item.longDescription,
                style = MaterialTheme.typography.bodyLarge,
                modifier = Modifier.padding(top = 8.dp)
            )
        }
    }
}

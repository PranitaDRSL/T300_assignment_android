package com.example.performancedemoapp.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.performancedemoapp.data.Item

@Composable
fun ListScreen(
    onItemClick: (Int) -> Unit,
    viewModel: PerformanceViewModel = viewModel()
) {
    val items by viewModel.items.collectAsState()

    // TODO: Task 2 - reportFullyDrawn
    // To measure TTFD (Time to Full Display), call reportFullyDrawn() 
    // when your content is fully loaded and visible to the user.
    // In this case, when 'items' is not empty and rendered.

    LazyColumn {
        items(items) { item ->
            ItemRow(item = item, onClick = { onItemClick(item.id) })
        }
    }
}

@Composable
fun ItemRow(item: Item, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
            .clickable(onClick = onClick)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            // Increased UI complexity to make Baseline Profile impact more visible
            Text(text = item.title, style = MaterialTheme.typography.titleLarge)
            Text(
                text = item.description, 
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.padding(top = 4.dp)
            )
            Text(
                text = "Tap to view details", 
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.padding(top = 8.dp)
            )
        }
    }
}

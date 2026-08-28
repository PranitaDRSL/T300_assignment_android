package com.example.myapplication

import android.graphics.BitmapFactory
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.unit.dp
import com.google.gson.Gson
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withContext
import java.net.URL
import java.text.SimpleDateFormat
import java.util.*

class MainActivity : ComponentActivity() {

    private lateinit var repository: NewsRepository

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        repository = NewsRepository(this)

        // Anti-pattern 4: Memory Leak
        // Passing 'this' (Activity) to a singleton that never clears the reference.
        NewsAnalyticsManager.logScreenView(this, "MainNewsFeed")

        setContent {
            NewsPulseTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background,
                ) {
                    NewsFeedScreen(repository)
                }
            }
        }
    }
}

@Composable
fun NewsFeedScreen(repository: NewsRepository) {
    var newsItems by remember { mutableStateOf<List<NewsItem>>(emptyList()) }
    var isLoading by (remember { mutableStateOf(value = false) })

    // Anti-pattern 6: Network Inefficiency
    // LaunchedEffect with Unit key runs once per Activity creation.
    // Without a ViewModel, screen rotation triggers a full re-fetch.
    LaunchedEffect(Unit) {
        isLoading = true
        
        // Anti-pattern 2: Main Thread Blocking
        // Parsing a large JSON payload synchronously on the main thread.
        val mockJson = generateLargeMockJson()
        val parsedItems = Gson().fromJson(mockJson, NewsResponse::class.java).articles
        
        // Anti-pattern 2: Main Thread Blocking
        // We intentionally perform blocking work on the main thread.
        // Note: Using runBlocking(Dispatchers.Main) here can cause a deadlock 
        // because LaunchedEffect already runs on the Main thread.
        Log.w("NewsPulse", "BLOCKING MAIN THREAD: Saving to DB...")
        repository.saveToDatabaseSync(parsedItems)
        
        // Simulating more work that should be in background
        newsItems = repository.getNewsFeed() 
        
        isLoading = false
    }

    if (isLoading) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = androidx.compose.ui.Alignment.Center) {
            CircularProgressIndicator()
        }
    } else {
        LazyColumn {
            items(newsItems) { item ->
                NewsItemRow(item)
            }
        }
    }
}

@Composable
fun NewsItemRow(item: NewsItem) {
    // Anti-pattern 5: Excessive Object Allocation
    // Allocating a new DateFormatter and HeavyDataTransformer on EVERY recomposition/scroll frame.
    val dateFormatter = SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault())
    val transformer = HeavyDataTransformer()
    val formattedDate = dateFormatter.format(Date(item.timestamp))
    val transformedTitle = transformer.transform(item.title)

    Card(
        modifier = Modifier
            .padding(8.dp)
            .fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            // Anti-pattern 3: UI Jank & Image Loading
            // Loading and decoding a high-res bitmap directly in the composition.
            // This happens on every scroll frame for each visible item.
            var bitmap by remember { mutableStateOf<android.graphics.Bitmap?>(null) }
            
            // Anti-pattern 3: Intentional blocking bitmap decode
            LaunchedEffect(item.imageUrl) {
                withContext(Dispatchers.IO) {
                    try {
                        val url = URL(item.imageUrl)
                        val connection = url.openConnection()
                        connection.connect()
                        val input = connection.getInputStream()
                        // Loading raw bitmap without resizing/downsampling
                        bitmap = BitmapFactory.decodeStream(input)
                    } catch (e: Exception) {
                        Log.e("NewsPulse", "Error loading image", e)
                    }
                }
            }

            bitmap?.let {
                Image(
                    bitmap = it.asImageBitmap(),
                    contentDescription = null,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(200.dp)
                )
            }

            Text(text = transformedTitle, style = MaterialTheme.typography.titleLarge)
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = item.content, style = MaterialTheme.typography.bodyMedium)
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = "Published: $formattedDate", style = MaterialTheme.typography.labelSmall)
        }
    }
}

class HeavyDataTransformer {
    init {
        // Simulating some "heavy" initialization cost
        val list = List(1000) { "item $it" }
        list.sorted()
    }
    
    fun transform(input: String): String {
        return input.uppercase(Locale.getDefault()).reversed().reversed()
    }
}

fun generateLargeMockJson(): String {
    val items = List(100) { i ->
        """{"id": $i, "title": "News $i", "content": "Content $i", "imageUrl": "url", "timestamp": ${System.currentTimeMillis()}}"""
    }
    return """{"articles": [${items.joinToString(",")}]}"""
}

@Composable
fun NewsPulseTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = lightColorScheme(),
        content = content
    )
}

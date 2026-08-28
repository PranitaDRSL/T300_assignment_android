package com.example.myapplication

import android.content.Context
import android.util.Log
import kotlinx.coroutines.delay
import java.util.UUID

class NewsRepository(private val context: Context) {

    /**
     * Anti-pattern 6: Network / Energy Inefficiency
     * This method fetches the entire list without any local caching or check.
     * It will be called redundantly on every config change in the UI.
     */
    suspend fun getNewsFeed(): List<NewsItem> {
        Log.i("NewsPulse", "Fetching fresh news from network...")
        
        // Simulating a heavy network request
        delay(1500)

        val items = mutableListOf<NewsItem>()
        for (i in 1..50) {
            items.add(
                NewsItem(
                    id = i,
                    title = "Breaking News Item #$i",
                    content = "This is the content for news article $i. " + 
                              "It contains some text to simulate a realistic payload.",
                    imageUrl = "https://picsum.photos/seed/${i}/800/600", // High res image
                    timestamp = System.currentTimeMillis() - (i * 1000 * 60)
                )
            )
        }
        
        Log.i("NewsPulse", "Fetch complete. Total items: ${items.size}")
        return items
    }
    
    /**
     * Helper to simulate the database write (which will be misused in MainActivity)
     */
    fun saveToDatabaseSync(items: List<NewsItem>) {
        val db = NewsDatabase.getDatabase(context)
        db.newsDao().insertAll(items)
    }

    /**
     * Helper to simulate the database read (which will be misused in MainActivity)
     */
    fun loadFromDatabaseSync(): List<NewsItem> {
        val db = NewsDatabase.getDatabase(context)
        return db.newsDao().getAllNews()
    }
}

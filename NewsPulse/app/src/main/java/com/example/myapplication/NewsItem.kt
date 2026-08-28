package com.example.myapplication

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.google.gson.annotations.SerializedName

@Entity(tableName = "news_items")
data class NewsItem(
    @PrimaryKey val id: Int,
    val title: String,
    val content: String,
    val imageUrl: String,
    val timestamp: Long
)

data class NewsResponse(
    @SerializedName("articles") val articles: List<NewsItem>
)

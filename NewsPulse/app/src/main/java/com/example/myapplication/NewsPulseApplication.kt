package com.example.myapplication

import android.app.Application
import android.util.Log

class NewsPulseApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        
        // Anti-pattern 1: Startup Delay
        // Simulating heavy synchronous initialization on the main thread.
        Log.d("NewsPulse", "Initializing heavy SDKs...")
        Thread.sleep(1200) 
        Log.d("NewsPulse", "Heavy initialization complete.")
    }
}

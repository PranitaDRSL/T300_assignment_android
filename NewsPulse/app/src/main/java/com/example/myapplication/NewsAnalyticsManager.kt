package com.example.myapplication

import android.app.Activity
import android.util.Log

/**
 * Anti-pattern 4: Memory Leak
 * This singleton holds a direct strong reference to an Activity.
 * When the Activity is destroyed, this reference prevents it from being GC'ed.
 */
object NewsAnalyticsManager {
    private var activityReference: Activity? = null

    fun logScreenView(activity: Activity, screenName: String) {
        // Direct leak: holding onto the activity instance indefinitely
        activityReference = activity
        Log.d("NewsAnalytics", "Logged view for $screenName in ${activity.localClassName}")
    }

    // Notice: There is no clearActivity() or similar cleanup method called in onDestroy()
}

package com.example.mediaplayerapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.mediaplayerapp.ui.theme.MediaPlayerAppTheme

class MainActivity : ComponentActivity() {
    private val viewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MediaPlayerAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Surface(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding),
                        color = MaterialTheme.colorScheme.background
                    ) {
                        MediaPlayerScreen(viewModel)
                    }
                }
            }
        }
    }
}

@Composable
fun MediaPlayerScreen(viewModel: MainViewModel) {
    val isPlaying by viewModel.isPlaying.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val errorMessage by viewModel.errorMessage.collectAsState()

    // TODO: Task 5 - Request Notification Permission for Android 13+ (Post-Notifications)
    
    // TODO: Task 6 - Use DisposableEffect or LifecycleObserver to initialize/release player on Start/Stop

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "MediaPlayerApp (Starter)",
            style = MaterialTheme.typography.headlineMedium
        )
        Spacer(modifier = Modifier.height(16.dp))

        // TODO: Task 1 - Use AndroidView to host Media3 PlayerView
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(250.dp)
                .background(Color.Black),
            contentAlignment = Alignment.Center
        ) {
            if (isLoading) {
                // Task 4: Show loading indicator
                CircularProgressIndicator(modifier = Modifier.size(48.dp))
            } else {
                Text(
                    text = "Player Placeholder",
                    color = Color.White,
                    style = MaterialTheme.typography.bodyLarge
                )
            }

            errorMessage?.let { msg ->
                // Task 4: Show error message
                Text(
                    text = msg,
                    color = Color.Red,
                    modifier = Modifier.padding(16.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // TODO: Task 2 - Add a Slider or Progress Bar for seeking

        // Playback Controls (Task 2)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Button(onClick = { viewModel.togglePlayPause() }) {
                Text(if (isPlaying) "Pause" else "Play")
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Selection UI (Task 3)
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                Button(onClick = { 
                    // TODO: Task 3 - Pass a local resource Uri string here
                    viewModel.playMedia("local_url_placeholder") 
                }) {
                    Text("Play Local")
                }
                Button(onClick = { 
                    // Task 3: Remote Video
                    viewModel.playMedia("https://storage.googleapis.com/gtv-videos-bucket/sample/BigBuckBunny.mp4") 
                }) {
                    Text("Play Remote")
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
            Button(onClick = { 
                // Task 4: Error Testing
                viewModel.playMedia("https://invalid.url/video.mp4") 
            }) {
                Text("Test Error Scenario")
            }
        }
        
        // TODO: Task 7 - Perform manual verification of background playback and notification controls
    }
}

package com.example.camerax

import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Camera
import androidx.compose.material.icons.filled.Cameraswitch
import androidx.compose.material.icons.filled.FlashAuto
import androidx.compose.material.icons.filled.FlashOff
import androidx.compose.material.icons.filled.FlashOn
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.example.camerax.ui.theme.CameraXTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CameraXTheme {
                // Task 1: CameraX Setup & Runtime Permission
                // TODO: Implement runtime permission logic using ActivityResultContracts.RequestPermission
                var hasCameraPermission by remember {
                    mutableStateOf(
                        ContextCompat.checkSelfPermission(
                            this,
                            Manifest.permission.CAMERA
                        ) == PackageManager.PERMISSION_GRANTED
                    )
                }

                val permissionLauncher = rememberLauncherForActivityResult(
                    contract = ActivityResultContracts.RequestPermission(),
                    onResult = { granted ->
                        hasCameraPermission = granted
                        if (!granted) {
                            Toast.makeText(this, "Camera permission is required", Toast.LENGTH_SHORT).show()
                        }
                    }
                )

                LaunchedEffect(key1 = true) {
                    if (!hasCameraPermission) {
                        permissionLauncher.launch(Manifest.permission.CAMERA)
                    }
                }

                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    if (hasCameraPermission) {
                        CameraStarterScreen(modifier = Modifier.padding(innerPadding))
                    } else {
                        Box(
                            modifier = Modifier.fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(text = "Please grant camera permission in settings")
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun CameraStarterScreen(modifier: Modifier = Modifier) {
    val context = LocalContext.current

    // TODO: Task 2 - Initialize ProcessCameraProvider and Preview use case
    // TODO: Task 4 - Initialize ImageCapture use case
    // TODO: Task 6 - Initialize ImageAnalysis use case
    // TODO: Task 7 - Initialize VideoCapture and Recorder

    var lensFacing by remember { mutableStateOf(0) } // 0 for Back, 1 for Front
    var flashMode by remember { mutableStateOf(0) } // 0: Off, 1: On, 2: Auto
    var isRecording by remember { mutableStateOf(false) }
    var zoomLevel by remember { mutableFloatStateOf(0f) }

    Box(modifier = modifier.fillMaxSize().background(Color.Black)) {
        
        // Task 2: Camera Preview
        // TODO: Add PreviewView using AndroidView
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text(text = "Camera Preview Area", color = Color.White)
        }

        // Task 5: Camera Controls (Zoom Slider)
        Column(
            modifier = Modifier
                .align(Alignment.CenterEnd)
                .padding(end = 16.dp)
        ) {
            Text(text = "Zoom", color = Color.White, style = MaterialTheme.typography.labelSmall)
            Slider(
                value = zoomLevel,
                onValueChange = { 
                    zoomLevel = it
                    // TODO: Task 5 - Implement zoom control using CameraControl
                },
                modifier = Modifier.size(width = 200.dp, height = 40.dp),
                valueRange = 0f..1f
            )
        }

        // Bottom Controls
        Column(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .padding(bottom = 32.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            
            // Task 5: Flash Controls
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                IconButton(onClick = { flashMode = 0 }) {
                    Icon(Icons.Default.FlashOff, contentDescription = "Flash Off", tint = if(flashMode == 0) Color.Yellow else Color.White)
                }
                IconButton(onClick = { flashMode = 1 }) {
                    Icon(Icons.Default.FlashOn, contentDescription = "Flash On", tint = if(flashMode == 1) Color.Yellow else Color.White)
                }
                IconButton(onClick = { flashMode = 2 }) {
                    Icon(Icons.Default.FlashAuto, contentDescription = "Flash Auto", tint = if(flashMode == 2) Color.Yellow else Color.White)
                }
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 16.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Task 3: Front & Back Camera Switching
                IconButton(onClick = { 
                    lensFacing = if (lensFacing == 0) 1 else 0 
                    // TODO: Task 3 - Rebind use cases with new CameraSelector
                }) {
                    Icon(
                        imageVector = Icons.Default.Cameraswitch,
                        contentDescription = "Switch Camera",
                        tint = Color.White,
                        modifier = Modifier.size(48.dp)
                    )
                }

                // Task 4: Image Capture
                IconButton(onClick = { 
                    // TODO: Task 4 - Implement takePhoto() logic
                    Toast.makeText(context, "Clicked Shutter", Toast.LENGTH_SHORT).show()
                }) {
                    Icon(
                        imageVector = Icons.Default.Camera,
                        contentDescription = "Take Photo",
                        tint = Color.White,
                        modifier = Modifier.size(64.dp)
                    )
                }

                // Task 7: Basic Video Capture
                IconButton(onClick = { 
                    isRecording = !isRecording
                    // TODO: Task 7 - Implement start/stop recording logic
                }) {
                    Icon(
                        imageVector = if (isRecording) Icons.Default.Stop else Icons.Default.Mic,
                        contentDescription = "Record Video",
                        tint = if (isRecording) Color.Red else Color.White,
                        modifier = Modifier.size(48.dp)
                    )
                }
            }
        }
        
        // Task 6: Image Analysis logs will appear in Logcat
        // TODO: Task 6 - Implement Analyzer to log frame metadata
    }
}

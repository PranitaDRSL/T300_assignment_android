package com.example.mediaplayerapp

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class MainViewModel : ViewModel() {
    
    // TODO: Task 1 & 5 - Declare MediaController or ExoPlayer variable here
    
    private val _isPlaying = MutableStateFlow(false)
    val isPlaying: StateFlow<Boolean> = _isPlaying.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage.asStateFlow()

    // TODO: Task 2 - Add StateFlows for current position and duration

    fun initializePlayer() {
        // TODO: Task 1 - Initialize ExoPlayer (Simple setup)
        // TODO: Task 5 - Alternatively, initialize MediaController for background playback
        // TODO: Task 4 - Add Player.Listener to observe state changes (buffering, error, etc.)
    }

    fun playMedia(url: String) {
        // TODO: Task 3 - Create MediaItem from Uri (local or remote)
        // TODO: Task 1 - Set media item, prepare and start playback
    }

    fun togglePlayPause() {
        // TODO: Task 2 - Implement play/pause logic using player.play() / player.pause()
    }

    fun seekTo(positionMs: Long) {
        // TODO: Task 2 - Implement seeking logic
    }

    override fun onCleared() {
        super.onCleared()
        // TODO: Task 6 - Release the player or controller to free resources
    }
}

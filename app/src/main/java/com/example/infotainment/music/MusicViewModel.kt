package com.example.infotainment.music

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import androidx.media3.common.MediaItem
import androidx.media3.common.Player
import androidx.media3.session.MediaController
import androidx.media3.session.SessionToken
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MusicViewModel @Inject constructor(
	application: Application,
	private val sessionToken: SessionToken,
	private val repository: MusicRepository
) : AndroidViewModel(application) {
	private val _isPlaying = MutableStateFlow(false)
	val isPlaying = _isPlaying.asStateFlow()

	private val _tracks = MutableStateFlow<List<Track>>(emptyList())
	val tracks = _tracks.asStateFlow()

	private var controller: MediaController? = null

	init {
		_tracks.value = repository.getSampleTracks()
		viewModelScope.launch {
			controller = MediaController.Builder(getApplication(), sessionToken).buildAsync().await()
			controller?.addListener(object : Player.Listener {
				override fun onIsPlayingChanged(isPlaying: Boolean) {
					_isPlaying.value = isPlaying
				}
			})
		}
	}

	fun togglePlayPause() {
		val c = controller ?: return
		if (c.isPlaying) c.pause() else c.playWhenReady = true
	}

	fun playTrack(track: Track) {
		val c = controller ?: return
		val item = MediaItem.Builder()
			.setMediaId(track.id)
			.setUri(track.url)
			.setMediaMetadata(
				androidx.media3.common.MediaMetadata.Builder()
					.setTitle(track.title)
					.setArtist(track.artist)
					.build()
			)
			.build()
		c.setMediaItem(item)
		c.prepare()
		c.playWhenReady = true
	}

	override fun onCleared() {
		controller?.release()
		super.onCleared()
	}
}

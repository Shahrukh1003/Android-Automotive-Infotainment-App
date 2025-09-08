package com.example.infotainment.music

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.infotainment.ui.LargeHeader
import androidx.compose.ui.unit.dp

@Composable
fun MusicScreenUI(vm: MusicViewModel = hiltViewModel()) {
	val tracks = vm.tracks.collectAsState().value
	val isPlaying = vm.isPlaying.collectAsState().value
	Column(modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.spacedBy(8.dp)) {
		LargeHeader("Music", "Sample playlist")
		Button(onClick = { vm.togglePlayPause() }) { Text(if (isPlaying) "Pause" else "Play") }
		LazyColumn {
			items(tracks) { t ->
				Button(onClick = { vm.playTrack(t) }) { Text("Play: ${t.title} - ${t.artist}") }
			}
		}
	}
}

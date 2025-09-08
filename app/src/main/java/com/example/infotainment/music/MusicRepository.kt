package com.example.infotainment.music

import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MusicRepository @Inject constructor() {
	fun getSampleTracks(): List<Track> = listOf(
		Track(
			id = "1",
			title = "Sample Beat",
			artist = "Demo",
			url = "https://samplelib.com/lib/preview/mp3/sample-3s.mp3"
		),
		Track(
			id = "2",
			title = "Ambient Flow",
			artist = "Demo",
			url = "https://samplelib.com/lib/preview/mp3/sample-6s.mp3"
		)
	)
}

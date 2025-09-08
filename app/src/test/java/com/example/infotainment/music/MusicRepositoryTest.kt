package com.example.infotainment.music

import org.junit.Assert.assertTrue
import org.junit.Test

class MusicRepositoryTest {
	@Test
	fun sample_tracks_non_empty() {
		val repo = MusicRepository()
		assertTrue(repo.getSampleTracks().isNotEmpty())
	}
}

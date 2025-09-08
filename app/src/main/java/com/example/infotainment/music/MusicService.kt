package com.example.infotainment.music

import android.app.Notification
import android.content.Intent
import androidx.media3.common.AudioAttributes
import androidx.media3.common.util.UnstableApi
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.session.MediaSession
import androidx.media3.session.MediaSessionService
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class MusicService : MediaSessionService() {
	private var mediaSession: MediaSession? = null
	private lateinit var player: ExoPlayer

	@UnstableApi
	override fun onCreate() {
		super.onCreate()
		player = ExoPlayer.Builder(this).build().apply {
			setAudioAttributes(
				AudioAttributes.Builder()
					.setUsage(androidx.media3.common.C.USAGE_MEDIA)
					.setContentType(androidx.media3.common.C.CONTENT_TYPE_MUSIC)
					.build(),
				true
			)
			playWhenReady = false
		}
		mediaSession = MediaSession.Builder(this, player).build()
	}

	override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
		return START_STICKY
	}

	override fun onGetSession(controllerInfo: MediaSession.ControllerInfo): MediaSession? {
		return mediaSession
	}

	override fun onDestroy() {
		mediaSession?.release()
		player.release()
		super.onDestroy()
	}
}

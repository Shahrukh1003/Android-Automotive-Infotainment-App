package com.example.infotainment.music

import android.content.ComponentName
import android.content.Context
import androidx.media3.session.MediaController
import androidx.media3.session.SessionToken

suspend fun buildMusicController(context: Context): MediaController {
	val token = SessionToken(context, ComponentName(context, MusicService::class.java))
	return MediaController.Builder(context, token).buildAsync().await()
}

package com.example.infotainment.di

import android.content.ComponentName
import android.content.Context
import com.example.infotainment.music.MusicService
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import androidx.media3.session.SessionToken

@Module
@InstallIn(SingletonComponent::class)
object AppModule {
	@Provides
	@Singleton
	fun provideSessionToken(@ApplicationContext context: Context): SessionToken {
		return SessionToken(context, ComponentName(context, MusicService::class.java))
	}
}

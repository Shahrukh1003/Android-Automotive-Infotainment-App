package com.example.infotainment

import android.app.Application
import com.example.infotainment.utils.Logger
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class InfotainmentApp : Application() {
	override fun onCreate() {
		super.onCreate()
		Thread.setDefaultUncaughtExceptionHandler { t, e ->
			Logger.e("Crash", "Uncaught exception in thread ${t.name}", e)
		}
	}
}

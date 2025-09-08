package com.example.infotainment.utils

import android.util.Log

object Logger {
	fun d(tag: String, msg: String) { Log.d(tag, msg) }
	fun i(tag: String, msg: String) { Log.i(tag, msg) }
	fun w(tag: String, msg: String, tr: Throwable? = null) { Log.w(tag, msg, tr) }
	fun e(tag: String, msg: String, tr: Throwable? = null) { Log.e(tag, msg, tr) }
}

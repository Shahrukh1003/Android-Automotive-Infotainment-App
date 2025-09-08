package com.example.infotainment.utils

import android.Manifest
import android.os.Build

object PermissionUtils {
	val locationPermissions: Array<String> = arrayOf(
		Manifest.permission.ACCESS_FINE_LOCATION,
		Manifest.permission.ACCESS_COARSE_LOCATION
	)

	val bluetoothPermissions: Array<String> = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
		arrayOf(
			Manifest.permission.BLUETOOTH_SCAN,
			Manifest.permission.BLUETOOTH_CONNECT
		)
	} else {
		arrayOf(
			Manifest.permission.BLUETOOTH,
			Manifest.permission.BLUETOOTH_ADMIN
		)
	}
}

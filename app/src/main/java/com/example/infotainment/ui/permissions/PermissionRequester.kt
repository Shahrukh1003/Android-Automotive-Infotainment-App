package com.example.infotainment.ui.permissions

import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.core.content.ContextCompat

@Composable
fun PermissionRequester(
	permissions: Array<String>,
	buttonLabel: String,
	onGranted: () -> Unit
) {
	val context = LocalContext.current
	val allGranted = remember { mutableStateOf(permissions.all { ContextCompat.checkSelfPermission(context, it) == PackageManager.PERMISSION_GRANTED }) }
	val launcher = rememberLauncherForActivityResult(ActivityResultContracts.RequestMultiplePermissions()) { result ->
		allGranted.value = result.values.all { it }
		if (allGranted.value) onGranted()
	}
	if (allGranted.value) {
		LaunchedEffect(Unit) { onGranted() }
		return
	}
	Button(onClick = { launcher.launch(permissions) }) { Text(buttonLabel) }
}

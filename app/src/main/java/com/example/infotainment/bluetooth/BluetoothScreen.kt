package com.example.infotainment.bluetooth

import android.Manifest
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.infotainment.ui.permissions.PermissionRequester
import com.example.infotainment.utils.Logger

@Composable
fun BluetoothScreenUI(vm: BluetoothViewModel = hiltViewModel()) {
	val context = LocalContext.current
	val isScanning by vm.isScanning.collectAsState()
	val devices by vm.devices.collectAsState()
	val connected by vm.connected.collectAsState()
	LaunchedEffect(Unit) { vm.loadPersisted(context) }
	Column(modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.spacedBy(8.dp)) {
		PermissionRequester(
			permissions = arrayOf(Manifest.permission.BLUETOOTH_SCAN, Manifest.permission.BLUETOOTH_CONNECT),
			buttonLabel = "Grant Bluetooth Permissions",
			onGranted = { /* ready */ }
		)
		Button(onClick = {
			try {
				if (isScanning) vm.stopScan(context) else vm.startScan(context)
			} catch (e: Exception) {
				Logger.e("BT", "Scan toggle failed", e)
			}
		}) { Text(if (isScanning) "Stop Scan" else "Start Scan") }
		Text("Connected: ${connected ?: "None"}")
		LazyColumn {
			items(devices) { name ->
				Button(onClick = { if (connected == name) vm.disconnect(context) else vm.connectTo(context, name) }) {
					Text(if (connected == name) "Disconnect: $name" else "Connect: $name")
				}
			}
		}
	}
}

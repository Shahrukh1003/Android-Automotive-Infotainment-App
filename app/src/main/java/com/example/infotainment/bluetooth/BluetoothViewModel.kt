package com.example.infotainment.bluetooth

import android.bluetooth.BluetoothAdapter
import android.bluetooth.BluetoothManager
import android.bluetooth.BluetoothProfile
import android.bluetooth.le.ScanCallback
import android.bluetooth.le.ScanResult
import android.content.Context
import android.content.SharedPreferences
import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class BluetoothViewModel @Inject constructor() : ViewModel() {
	private val _isScanning = MutableStateFlow(false)
	val isScanning = _isScanning.asStateFlow()

	private val _devices = MutableStateFlow(listOf<String>())
	val devices = _devices.asStateFlow()

	private val _connected = MutableStateFlow<String?>(null)
	val connected = _connected.asStateFlow()

	private var callback: ScanCallback? = null

	private fun prefs(context: Context): SharedPreferences = context.getSharedPreferences("bt_prefs", Context.MODE_PRIVATE)

	fun loadPersisted(context: Context) {
		val saved = prefs(context).getStringSet("known_devices", emptySet()) ?: emptySet()
		_devices.value = saved.toList()
		_connected.value = prefs(context).getString("connected_device", null)
	}

	fun startScan(context: Context) {
		val manager = context.getSystemService(Context.BLUETOOTH_SERVICE) as BluetoothManager
		val adapter: BluetoothAdapter = manager.adapter ?: return
		val scanner = adapter.bluetoothLeScanner ?: return
		val known = _devices.value.toMutableList()
		val cb = object : ScanCallback() {
			override fun onScanResult(callbackType: Int, result: ScanResult) {
				val name = result.device.name ?: result.device.address ?: "Unknown"
				if (!known.contains(name)) {
					known.add(name)
					_devices.value = known.toList()
					prefs(context).edit().putStringSet("known_devices", known.toSet()).apply()
				}
			}
		}
		callback = cb
		scanner.startScan(cb)
		_isScanning.value = true
	}

	fun stopScan(context: Context) {
		val manager = context.getSystemService(Context.BLUETOOTH_SERVICE) as BluetoothManager
		val adapter: BluetoothAdapter = manager.adapter ?: return
		val scanner = adapter.bluetoothLeScanner ?: return
		callback?.let { scanner.stopScan(it) }
		_isScanning.value = false
	}

	fun connectTo(context: Context, name: String) {
		// For demo, mark as connected; real code would use BluetoothGatt/connect APIs
		_connected.value = name
		prefs(context).edit().putString("connected_device", name).apply()
	}

	fun disconnect(context: Context) {
		_connected.value = null
		prefs(context).edit().remove("connected_device").apply()
	}
}

package com.example.infotainment.vehicle

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.stateIn
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf

@Composable
fun VehicleBar() {
	val stream = remember { VehicleRepository.vehicleStream() }
	val state = remember { mutableStateOf(VehicleRepository.VehicleState(0, 80)) }
	LaunchedEffect(Unit) {
		stream.collect { state.value = it }
	}
	Row(
		modifier = Modifier
			.fillMaxWidth()
			.padding(horizontal = 16.dp, vertical = 8.dp),
		horizontalArrangement = Arrangement.SpaceBetween
	) {
		Text("Speed: ${state.value.speedKph} km/h", style = MaterialTheme.typography.titleMedium)
		Text("Fuel: ${state.value.fuelPercent}%", style = MaterialTheme.typography.titleMedium)
	}
}

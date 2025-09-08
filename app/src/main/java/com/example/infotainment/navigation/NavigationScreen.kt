package com.example.infotainment.navigation

import android.Manifest
import android.content.pm.PackageManager
import android.location.Geocoder
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.app.ActivityCompat
import com.example.infotainment.ui.permissions.PermissionRequester
import com.example.infotainment.utils.Logger
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.MapProperties
import com.google.maps.android.compose.MapUiSettings
import com.google.maps.android.compose.Marker
import com.google.maps.android.compose.Polyline
import java.util.Locale

@Composable
fun NavigationScreenUI() {
	val context = LocalContext.current
	val hasLocation = remember { mutableStateOf(false) }
	val query = remember { mutableStateOf("") }
	val origin = remember { mutableStateOf(LatLng(12.9716, 77.5946)) } // Bangalore default
	val destination = remember { mutableStateOf<LatLng?>(null) }
	val routePoints = remember { mutableStateOf<List<LatLng>>(emptyList()) }
	Column(modifier = Modifier.fillMaxSize()) {
		Box(modifier = Modifier.weight(1f)) {
			GoogleMap(
				modifier = Modifier.fillMaxSize(),
				properties = MapProperties(isMyLocationEnabled = hasLocation.value),
				uiSettings = MapUiSettings(myLocationButtonEnabled = true, zoomControlsEnabled = true)
			) {
				Marker(position = origin.value, title = "Origin")
				destination.value?.let { Marker(position = it, title = "Destination") }
				if (routePoints.value.isNotEmpty()) {
					Polyline(points = routePoints.value)
				}
			}
		}
		PermissionRequester(
			permissions = arrayOf(Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.ACCESS_COARSE_LOCATION),
			buttonLabel = "Grant Location Permission",
			onGranted = { hasLocation.value = true }
		)
		OutlinedTextField(
			value = query.value,
			onValueChange = { query.value = it },
			modifier = Modifier.padding(16.dp),
			label = { Text("Destination") }
		)
		Button(modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp), onClick = {
			try {
				val geocoder = Geocoder(context, Locale.getDefault())
				val results = geocoder.getFromLocationName(query.value, 1)
				if (!results.isNullOrEmpty()) {
					val r = results.first()
					destination.value = LatLng(r.latitude, r.longitude)
					// Straight-line preview between origin and destination
					routePoints.value = listOf(origin.value, destination.value!!)
				} else {
					Logger.w("Nav", "No geocode results for ${query.value}")
				}
			} catch (e: Exception) {
				Logger.e("Nav", "Geocoding failed", e)
			}
		}) { Text("Search & Preview Route") }
	}
}

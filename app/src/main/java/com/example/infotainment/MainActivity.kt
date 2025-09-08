package com.example.infotainment

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.icons.Icons
import androidx.compose.material3.icons.filled.Bluetooth
import androidx.compose.material3.icons.filled.Map
import androidx.compose.material3.icons.filled.MusicNote
import androidx.compose.ui.Modifier
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.infotainment.bluetooth.BluetoothScreenUI
import com.example.infotainment.music.MusicScreenUI
import com.example.infotainment.navigation.NavigationScreenUI
import com.example.infotainment.vehicle.VehicleBar

class MainActivity : ComponentActivity() {
	override fun onCreate(savedInstanceState: Bundle?) {
		super.onCreate(savedInstanceState)
		setContent {
			MaterialTheme {
				val navController = rememberNavController()
				val items = listOf(
					BottomItem.Music,
					BottomItem.Navigation,
					BottomItem.Bluetooth
				)
				Scaffold(
					topBar = { VehicleBar() },
					bottomBar = {
						NavigationBar {
							val navBackStackEntry by navController.currentBackStackEntryAsState()
							val currentDestination = navBackStackEntry?.destination?.route
							items.forEach { item ->
								NavigationBarItem(
									selected = currentDestination == item.route,
									onClick = {
										navController.navigate(item.route) {
											popUpTo(navController.graph.findStartDestination().id) {
												saveState = true
											}
											launchSingleTop = true
											restoreState = true
										}
									},
									icon = { androidx.compose.material3.Icon(imageVector = item.icon, contentDescription = item.label) },
									label = { Text(item.label) }
								)
							}
						}
					}
				) { paddingValues ->
					NavHost(
						navController = navController,
						startDestination = BottomItem.Music.route,
						modifier = Modifier.fillMaxSize()
					) {
						composable(BottomItem.Music.route) { MusicScreenUI() }
						composable(BottomItem.Navigation.route) { NavigationScreenUI() }
						composable(BottomItem.Bluetooth.route) { BluetoothScreenUI() }
					}
				}
			}
		}
	}
}

private sealed class BottomItem(val route: String, val label: String, val icon: androidx.compose.ui.graphics.vector.ImageVector) {
	data object Music : BottomItem("music", "Music", Icons.Filled.MusicNote)
	data object Navigation : BottomItem("nav", "Nav", Icons.Filled.Map)
	data object Bluetooth : BottomItem("bt", "BT", Icons.Filled.Bluetooth)
}

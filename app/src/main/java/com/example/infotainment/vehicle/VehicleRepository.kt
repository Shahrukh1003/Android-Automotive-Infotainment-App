package com.example.infotainment.vehicle

import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlin.random.Random

object VehicleRepository {
	data class VehicleState(val speedKph: Int, val fuelPercent: Int)

	fun vehicleStream(): Flow<VehicleState> = flow {
		var speed = 0
		var fuel = 80
		while (true) {
			speed = (speed + Random.nextInt(-2, 5)).coerceIn(0, 140)
			fuel = (fuel - Random.nextInt(0, 1)).coerceIn(0, 100)
			emit(VehicleState(speed, fuel))
			delay(1000)
		}
	}
}

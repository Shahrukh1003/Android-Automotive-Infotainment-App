# InfotainmentApp

Android Automotive-style Infotainment app showcasing Music, Navigation, Bluetooth connectivity, and simulated vehicle data with a modern, scalable architecture using Jetpack Compose, Hilt, and Media3.

## Modules & Features
- Music: Media3 service + controller, playlist, play/pause, notification-ready
- Navigation: Google Maps Compose, location permissions
- Bluetooth: BLE scan skeleton, runtime permissions
- Vehicle: Simulated speed/fuel top bar for cockpit HMI feel

## Tech Stack
- Kotlin, Jetpack Compose (Material3), Hilt DI
- Media3 (ExoPlayer, Session)
- Maps Compose, Play Services Maps
- Android BLE APIs
- Coroutines/Flows

## Run
1. Android Studio (JDK 17). Add to `local.properties`:
```
MAPS_API_KEY=YOUR_KEY_HERE
```
2. Build and run. Grant Location, Bluetooth, Notifications as prompted.

## Tests
- Unit tests: `./gradlew testDebugUnitTest`
- Instrumentation (Compose): `./gradlew connectedDebugAndroidTest`

## CI
- GitHub Actions workflow builds and runs unit tests on push/PR.

## Mapping to Internship JD (Cockpit & Connectivity)
- Infotainment/HMI: Music module (Media3), Maps UI, large touch targets (Material3)
- Connectivity: Bluetooth scanning and permission flows
- Middleware/Framework: Foreground media service, Hilt DI, navigation architecture
- Testing: Unit + UI tests, ADB/logcat-friendly logs
- CI/CD: GitHub Actions workflow included
- Languages: Kotlin (primary); structure amenable to Java/Rust interop additions

## Next Enhancements
- Media notification actions with `MediaStyle`
- Destination search and route preview
- Persist paired devices and connection state

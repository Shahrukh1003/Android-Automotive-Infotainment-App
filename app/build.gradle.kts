plugins {
	id("com.android.application")
	id("org.jetbrains.kotlin.android")
	id("com.google.dagger.hilt.android")
	kotlin("kapt")
}

android {
	namespace = "com.example.infotainment"
	compileSdk = 34

	defaultConfig {
		applicationId = "com.example.infotainment"
		minSdk = 26
		targetSdk = 34
		versionCode = 1
		versionName = "1.0"
		vectorDrawables.useSupportLibrary = true
		testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"

		if (project.hasProperty("MAPS_API_KEY")) {
			resValue("string", "maps_api_key", project.properties["MAPS_API_KEY"].toString())
		}
	}

	buildTypes {
		release {
			isMinifyEnabled = true
			proguardFiles(
				getDefaultProguardFile("proguard-android-optimize.txt"),
				"proguard-rules.pro"
			)
		}
		debug {
			isMinifyEnabled = false
		}
	}

	buildFeatures {
		compose = true
		buildConfig = true
	}

	composeOptions {
		kotlinCompilerExtensionVersion = "1.5.14"
	}

	packaging {
		resources {
			excludes += "/META-INF/{AL2.0,LGPL2.1}"
		}
	}
}

dependencies {
	val composeBom = platform("androidx.compose:compose-bom:2024.06.00")
	implementation(composeBom)
	androidTestImplementation(composeBom)

	implementation("androidx.core:core-ktx:1.13.1")
	implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.8.4")
	implementation("androidx.activity:activity-compose:1.9.1")
	implementation("androidx.compose.ui:ui")
	implementation("androidx.compose.ui:ui-tooling-preview")
	debugImplementation("androidx.compose.ui:ui-tooling")
	implementation("androidx.compose.material3:material3:1.2.1")
	implementation("androidx.navigation:navigation-compose:2.7.7")

	// Hilt
	implementation("com.google.dagger:hilt-android:2.51.1")
	kapt("com.google.dagger:hilt-android-compiler:2.51.1")
	implementation("androidx.hilt:hilt-navigation-compose:1.2.0")

	// Coroutines
	implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.8.1")
	implementation("org.jetbrains.kotlinx:kotlinx-coroutines-guava:1.8.1")
	testImplementation("org.jetbrains.kotlinx:kotlinx-coroutines-test:1.8.1")

	// Media3 (ExoPlayer + Session for notifications/controllers)
	implementation("androidx.media3:media3-exoplayer:1.3.1")
	implementation("androidx.media3:media3-ui:1.3.1")
	implementation("androidx.media3:media3-session:1.3.1")

	// Google Maps Compose (stub; requires API key in manifest)
	implementation("com.google.maps.android:maps-compose:4.3.3")
	implementation("com.google.android.gms:play-services-maps:19.0.0")

	// Bluetooth
	implementation("androidx.appcompat:appcompat:1.7.0")
	implementation("androidx.core:core-splashscreen:1.0.1")

	// Testing
	testImplementation("junit:junit:4.13.2")
	androidTestImplementation("androidx.test.ext:junit:1.2.1")
	androidTestImplementation("androidx.test.espresso:espresso-core:3.6.1")
	androidTestImplementation("androidx.compose.ui:ui-test-junit4")
	debugImplementation("androidx.compose.ui:ui-test-manifest")
}

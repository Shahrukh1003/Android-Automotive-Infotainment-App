package com.example.infotainment.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun LargeHeader(title: String, subtitle: String? = null) {
	Column(
		modifier = Modifier
			.fillMaxWidth()
			.padding(24.dp),
		horizontalAlignment = Alignment.CenterHorizontally,
		verticalArrangement = Arrangement.spacedBy(8.dp)
	) {
		Text(text = title, style = MaterialTheme.typography.headlineLarge)
		if (subtitle != null) {
			Text(text = subtitle, style = MaterialTheme.typography.titleMedium)
		}
	}
}

@Composable
fun LargeButton(label: String, onClick: () -> Unit) {
	Button(
		modifier = Modifier
			.fillMaxWidth()
			.padding(horizontal = 24.dp),
		onClick = onClick
	) { Text(label) }
}

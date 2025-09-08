package com.example.infotainment

import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import org.junit.Rule
import org.junit.Test

class MainActivityTest {
	@get:Rule
	val composeTestRule = createAndroidComposeRule<MainActivity>()

	@Test
	fun tabs_render() {
		composeTestRule.onNodeWithText("Music").assertExists()
		composeTestRule.onNodeWithText("Nav").assertExists()
		composeTestRule.onNodeWithText("BT").assertExists()
	}
}

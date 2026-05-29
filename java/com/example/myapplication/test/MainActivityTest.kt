package com.example.myapplication.test

import androidx.compose.material.MaterialTheme
import androidx.compose.material.Surface
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Modifier
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import com.example.myapplication.DefaultPreview
import com.example.myapplication.Greeting
import com.example.myapplication.ui.theme.MyApplicationTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

@RunWith(RobolectricTestRunner::class)
class GreetingTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun greeting_displaysHelloAndroid() {
        composeTestRule.setContent {
            Greeting("Android")
        }
        composeTestRule.onNodeWithText("Hello Android!").assertIsDisplayed()
    }

    @Test
    fun greeting_displaysHelloWorld() {
        composeTestRule.setContent {
            Greeting("World")
        }
        composeTestRule.onNodeWithText("Hello World!").assertIsDisplayed()
    }

    @Test
    fun greeting_displaysEmptyName() {
        composeTestRule.setContent {
            Greeting("")
        }
        composeTestRule.onNodeWithText("Hello !").assertIsDisplayed()
    }

    @Test
    fun greeting_displaysSpecialCharacters() {
        composeTestRule.setContent {
            Greeting("@User#1")
        }
        composeTestRule.onNodeWithText("Hello @User#1!").assertIsDisplayed()
    }

    @Test
    fun greeting_displaysLongName() {
        val longName = "A".repeat(100)
        composeTestRule.setContent {
            Greeting(longName)
        }
        composeTestRule.onNodeWithText("Hello $longName!").assertIsDisplayed()
    }

    @Test
    fun greeting_displaysNameWithSpaces() {
        composeTestRule.setContent {
            Greeting("John Doe")
        }
        composeTestRule.onNodeWithText("Hello John Doe!").assertIsDisplayed()
    }

    @Test
    fun greeting_displaysNameWithUnicode() {
        composeTestRule.setContent {
            Greeting("\u00e9\u00e8\u00ea")
        }
        composeTestRule.onNodeWithText("Hello \u00e9\u00e8\u00ea!").assertIsDisplayed()
    }

    @Test
    fun greeting_textExistsInSemanticTree() {
        composeTestRule.setContent {
            Greeting("Test")
        }
        composeTestRule.onNodeWithText("Hello Test!").assertExists()
    }
}

@RunWith(RobolectricTestRunner::class)
class DefaultPreviewTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun defaultPreview_renders() {
        composeTestRule.setContent {
            DefaultPreview()
        }
        composeTestRule.onNodeWithText("Hello Android!").assertIsDisplayed()
    }

    @Test
    fun defaultPreview_containsGreeting() {
        composeTestRule.setContent {
            DefaultPreview()
        }
        composeTestRule.onNodeWithText("Hello Android!").assertExists()
    }
}

@RunWith(RobolectricTestRunner::class)
class MainActivityContentTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun mainContent_rendersWithTheme() {
        composeTestRule.setContent {
            MyApplicationTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colors.background
                ) {
                    Greeting("Android")
                }
            }
        }
        composeTestRule.onNodeWithText("Hello Android!").assertIsDisplayed()
    }

    @Test
    fun mainContent_rendersWithDarkTheme() {
        composeTestRule.setContent {
            MyApplicationTheme(darkTheme = true) {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colors.background
                ) {
                    Greeting("Android")
                }
            }
        }
        composeTestRule.onNodeWithText("Hello Android!").assertIsDisplayed()
    }

    @Test
    fun mainContent_rendersWithLightTheme() {
        composeTestRule.setContent {
            MyApplicationTheme(darkTheme = false) {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colors.background
                ) {
                    Greeting("Android")
                }
            }
        }
        composeTestRule.onNodeWithText("Hello Android!").assertIsDisplayed()
    }

    @Test
    fun mainContent_greetingInsideSurface() {
        composeTestRule.setContent {
            MyApplicationTheme {
                Surface(color = MaterialTheme.colors.background) {
                    Greeting("Surface")
                }
            }
        }
        composeTestRule.onNodeWithText("Hello Surface!").assertIsDisplayed()
    }
}

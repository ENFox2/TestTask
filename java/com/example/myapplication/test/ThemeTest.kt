package com.example.myapplication.test

import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import com.example.myapplication.ui.theme.MyApplicationTheme
import com.example.myapplication.ui.theme.Purple200
import com.example.myapplication.ui.theme.Purple500
import com.example.myapplication.ui.theme.Purple700
import com.example.myapplication.ui.theme.Teal200
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

@RunWith(RobolectricTestRunner::class)
class ThemeTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun lightTheme_usesPurple500Primary() {
        var primaryColor: androidx.compose.ui.graphics.Color? = null
        composeTestRule.setContent {
            MyApplicationTheme(darkTheme = false) {
                primaryColor = MaterialTheme.colors.primary
                Text("Theme test")
            }
        }
        composeTestRule.waitForIdle()
        assertEquals(Purple500, primaryColor)
    }

    @Test
    fun lightTheme_usesPurple700PrimaryVariant() {
        var primaryVariantColor: androidx.compose.ui.graphics.Color? = null
        composeTestRule.setContent {
            MyApplicationTheme(darkTheme = false) {
                primaryVariantColor = MaterialTheme.colors.primaryVariant
                Text("Theme test")
            }
        }
        composeTestRule.waitForIdle()
        assertEquals(Purple700, primaryVariantColor)
    }

    @Test
    fun lightTheme_usesTeal200Secondary() {
        var secondaryColor: androidx.compose.ui.graphics.Color? = null
        composeTestRule.setContent {
            MyApplicationTheme(darkTheme = false) {
                secondaryColor = MaterialTheme.colors.secondary
                Text("Theme test")
            }
        }
        composeTestRule.waitForIdle()
        assertEquals(Teal200, secondaryColor)
    }

    @Test
    fun lightTheme_isNotDark() {
        var isDark: Boolean? = null
        composeTestRule.setContent {
            MyApplicationTheme(darkTheme = false) {
                isDark = MaterialTheme.colors.isLight
                Text("Theme test")
            }
        }
        composeTestRule.waitForIdle()
        assertEquals(true, isDark)
    }

    @Test
    fun darkTheme_usesPurple200Primary() {
        var primaryColor: androidx.compose.ui.graphics.Color? = null
        composeTestRule.setContent {
            MyApplicationTheme(darkTheme = true) {
                primaryColor = MaterialTheme.colors.primary
                Text("Theme test")
            }
        }
        composeTestRule.waitForIdle()
        assertEquals(Purple200, primaryColor)
    }

    @Test
    fun darkTheme_usesPurple700PrimaryVariant() {
        var primaryVariantColor: androidx.compose.ui.graphics.Color? = null
        composeTestRule.setContent {
            MyApplicationTheme(darkTheme = true) {
                primaryVariantColor = MaterialTheme.colors.primaryVariant
                Text("Theme test")
            }
        }
        composeTestRule.waitForIdle()
        assertEquals(Purple700, primaryVariantColor)
    }

    @Test
    fun darkTheme_usesTeal200Secondary() {
        var secondaryColor: androidx.compose.ui.graphics.Color? = null
        composeTestRule.setContent {
            MyApplicationTheme(darkTheme = true) {
                secondaryColor = MaterialTheme.colors.secondary
                Text("Theme test")
            }
        }
        composeTestRule.waitForIdle()
        assertEquals(Teal200, secondaryColor)
    }

    @Test
    fun darkTheme_isDark() {
        var isDark: Boolean? = null
        composeTestRule.setContent {
            MyApplicationTheme(darkTheme = true) {
                isDark = MaterialTheme.colors.isLight
                Text("Theme test")
            }
        }
        composeTestRule.waitForIdle()
        assertEquals(false, isDark)
    }

    @Test
    fun theme_rendersChildContent() {
        composeTestRule.setContent {
            MyApplicationTheme {
                Text("Child content")
            }
        }
        composeTestRule.onNodeWithText("Child content").assertIsDisplayed()
    }

    @Test
    fun theme_rendersMultipleChildren() {
        composeTestRule.setContent {
            MyApplicationTheme {
                Text("First child")
                Text("Second child")
            }
        }
        composeTestRule.onNodeWithText("First child").assertIsDisplayed()
        composeTestRule.onNodeWithText("Second child").assertIsDisplayed()
    }
}

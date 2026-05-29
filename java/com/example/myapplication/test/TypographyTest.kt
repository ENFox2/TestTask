package com.example.myapplication.test

import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.myapplication.ui.theme.Typography
import org.junit.Assert.assertEquals
import org.junit.Test

class TypographyTest {

    @Test
    fun body1_hasDefaultFontFamily() {
        assertEquals(FontFamily.Default, Typography.body1.fontFamily)
    }

    @Test
    fun body1_hasNormalFontWeight() {
        assertEquals(FontWeight.Normal, Typography.body1.fontWeight)
    }

    @Test
    fun body1_has16spFontSize() {
        assertEquals(16.sp, Typography.body1.fontSize)
    }

    @Test
    fun body1_allPropertiesMatch() {
        val body1 = Typography.body1
        assertEquals(FontFamily.Default, body1.fontFamily)
        assertEquals(FontWeight.Normal, body1.fontWeight)
        assertEquals(16.sp, body1.fontSize)
    }
}

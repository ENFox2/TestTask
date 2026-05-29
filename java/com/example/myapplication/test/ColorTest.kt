package com.example.myapplication.test

import androidx.compose.ui.graphics.Color
import com.example.myapplication.ui.theme.Purple200
import com.example.myapplication.ui.theme.Purple500
import com.example.myapplication.ui.theme.Purple700
import com.example.myapplication.ui.theme.Teal200
import org.junit.Assert.assertEquals
import org.junit.Test

class ColorTest {

    @Test
    fun purple200_hasCorrectValue() {
        assertEquals(Color(0xFFBB86FC), Purple200)
    }

    @Test
    fun purple500_hasCorrectValue() {
        assertEquals(Color(0xFF6200EE), Purple500)
    }

    @Test
    fun purple700_hasCorrectValue() {
        assertEquals(Color(0xFF3700B3), Purple700)
    }

    @Test
    fun teal200_hasCorrectValue() {
        assertEquals(Color(0xFF03DAC5), Teal200)
    }

    @Test
    fun purple200_isNotEqualToPurple500() {
        assert(Purple200 != Purple500)
    }

    @Test
    fun purple500_isNotEqualToPurple700() {
        assert(Purple500 != Purple700)
    }

    @Test
    fun teal200_isNotEqualToPurples() {
        assert(Teal200 != Purple200)
        assert(Teal200 != Purple500)
        assert(Teal200 != Purple700)
    }

    @Test
    fun allColors_haveFullAlpha() {
        assertEquals(1f, Purple200.alpha)
        assertEquals(1f, Purple500.alpha)
        assertEquals(1f, Purple700.alpha)
        assertEquals(1f, Teal200.alpha)
    }
}

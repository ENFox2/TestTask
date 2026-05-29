package com.example.myapplication.test

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.unit.dp
import com.example.myapplication.ui.theme.Shapes
import org.junit.Assert.assertEquals
import org.junit.Test

class ShapeTest {

    @Test
    fun smallShape_hasCorrectCornerRadius() {
        assertEquals(RoundedCornerShape(4.dp), Shapes.small)
    }

    @Test
    fun mediumShape_hasCorrectCornerRadius() {
        assertEquals(RoundedCornerShape(4.dp), Shapes.medium)
    }

    @Test
    fun largeShape_hasCorrectCornerRadius() {
        assertEquals(RoundedCornerShape(0.dp), Shapes.large)
    }

    @Test
    fun smallAndMedium_areSameShape() {
        assertEquals(Shapes.small, Shapes.medium)
    }

    @Test
    fun largeShape_hasNoRounding() {
        assertEquals(RoundedCornerShape(0.dp), Shapes.large)
    }
}

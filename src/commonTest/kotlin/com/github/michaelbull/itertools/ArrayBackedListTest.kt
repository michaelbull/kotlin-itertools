package com.github.michaelbull.itertools

import kotlin.test.Test
import kotlin.test.assertEquals

class ArrayBackedListTest {

    @Test
    fun `array backed list of size 0 is empty`() {
        val expected = emptyList<Int>()
        val actual = arrayBackedList(0) { it }
        assertEquals(expected, actual)
    }

    @Test
    fun `array backed list of size 3 holds the result of init for each index`() {
        val expected = listOf('A', 'B', 'C')
        val actual = arrayBackedList(3) { 'A' + it }
        assertEquals(expected, actual)
    }

    @Test
    fun `array backed list holds null elements`() {
        val expected = listOf<Char?>(null, null)
        val actual = arrayBackedList<Char?>(2) { null }
        assertEquals(expected, actual)
    }
}

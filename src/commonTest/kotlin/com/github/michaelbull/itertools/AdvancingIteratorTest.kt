package com.github.michaelbull.itertools

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class AdvancingIteratorTest {

    @Test
    fun `advancing iterator returns the current value then each value advanced to`() {
        var value = 0

        val iterator = advancingIterator(
            advance = { ++value < 3 },
            current = { value },
        )

        val expected = listOf(0, 1, 2)
        val actual = iterator.asSequence().toList()
        assertEquals(expected, actual)
    }

    @Test
    fun `advancing iterator returns elements when hasNext is not called`() {
        var value = 0

        val iterator = advancingIterator(
            advance = { ++value < 3 },
            current = { value },
        )

        val expected = listOf(0, 1, 2)
        val actual = List(3) { iterator.next() }
        assertEquals(expected, actual)
    }

    @Test
    fun `advancing iterator returns every element when hasNext is called repeatedly`() {
        var value = 0

        val iterator = advancingIterator(
            advance = { ++value < 3 },
            current = { value },
        )

        val expected = listOf(0, 1, 2)

        val actual = buildList {
            while (iterator.hasNext() && iterator.hasNext()) {
                add(iterator.next())
            }
        }

        assertEquals(expected, actual)
    }

    @Test
    fun `advancing iterator does not advance until the next element is asked for`() {
        var advances = 0

        val iterator = advancingIterator(
            advance = { ++advances < 3 },
            current = { 'A' },
        )

        val element = iterator.next()

        val expected = 'A' to 0
        val actual = element to advances
        assertEquals(expected, actual)
    }

    @Test
    fun `advancing iterator stays ended when advance would return true again`() {
        var value = 0

        val iterator = advancingIterator(
            advance = { ++value != 2 },
            current = { value },
        )

        val elements = iterator.asSequence().toList()

        val expected = listOf(0, 1) to false
        val actual = elements to iterator.hasNext()
        assertEquals(expected, actual)
    }

    @Test
    fun `advancing iterator throws when next is called after the last element`() {
        val iterator = advancingIterator(
            advance = { false },
            current = { 'A' },
        )

        assertFailsWith<NoSuchElementException> {
            List(2) { iterator.next() }
        }
    }
}

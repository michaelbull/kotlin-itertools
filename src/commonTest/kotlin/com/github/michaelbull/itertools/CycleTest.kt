package com.github.michaelbull.itertools

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class CycleTest {

    @Test
    fun `cycle of empty iterable returns empty sequence`() {
        val expected = emptyList<Int>()
        val actual = emptyList<Int>().cycle().toList()
        assertEquals(expected, actual)
    }

    @Test
    fun `cycle of 1 element repeats indefinitely`() {
        val expected = listOf('A', 'A', 'A', 'A', 'A')
        val actual = "A".toList().cycle().take(5).toList()
        assertEquals(expected, actual)
    }

    @Test
    fun `cycle of 2 elements alternates indefinitely`() {
        val expected = listOf('A', 'B', 'A', 'B', 'A', 'B')
        val actual = "AB".toList().cycle().take(6).toList()
        assertEquals(expected, actual)
    }

    @Test
    fun `cycle of 3 elements repeats in order`() {
        val expected = listOf('A', 'B', 'C', 'A', 'B', 'C', 'A')
        val actual = "ABC".toList().cycle().take(7).toList()
        assertEquals(expected, actual)
    }

    @Test
    fun `cycle take 0 returns empty list`() {
        val expected = emptyList<Char>()
        val actual = "ABC".toList().cycle().take(0).toList()
        assertEquals(expected, actual)
    }

    @Test
    fun `cycle take less than one full cycle`() {
        val expected = listOf('A', 'B')
        val actual = "ABCD".toList().cycle().take(2).toList()
        assertEquals(expected, actual)
    }

    @Test
    fun `cycle starts from the first element on every iteration`() {
        val cycled = "ABC".toList().cycle()

        val expected = listOf(
            listOf('A', 'B'),
            listOf('A', 'B'),
        )

        val actual = List(2) { cycled.take(2).toList() }
        assertEquals(expected, actual)
    }

    @Test
    fun `cycle does not read the iterable until iterated`() {
        val source = mutableListOf<Char>()
        val cycled = source.cycle()
        source += "AB".toList()

        val expected = listOf('A', 'B', 'A')
        val actual = cycled.take(3).toList()
        assertEquals(expected, actual)
    }

    @Test
    fun `cycle ends when a later pass over the iterable is empty`() {
        val passes = ArrayDeque(listOf("AB".toList(), emptyList()))
        val source = Iterable { passes.removeFirst().iterator() }

        val expected = listOf('A', 'B')
        val actual = source.cycle().toList()
        assertEquals(expected, actual)
    }

    @Test
    fun `cycle stays ended when the iterable gains elements`() {
        val source = mutableListOf<Char>()
        val iterator = source.cycle().iterator()
        val before = iterator.hasNext()
        source += 'A'
        val after = iterator.hasNext()

        val expected = false to false
        val actual = before to after
        assertEquals(expected, actual)
    }

    @Test
    fun `cycle returns elements when hasNext is not called`() {
        val iterator = "AB".toList().cycle().iterator()

        val expected = listOf('A', 'B', 'A')
        val actual = List(3) { iterator.next() }
        assertEquals(expected, actual)
    }

    @Test
    fun `cycle of empty iterable throws when next is called`() {
        val iterator = emptyList<Int>().cycle().iterator()

        assertFailsWith<NoSuchElementException> {
            iterator.next()
        }
    }

    @Test
    fun `cycle times 0 returns empty sequence`() {
        val expected = emptyList<Char>()
        val actual = "ABC".toList().cycle(times = 0).toList()
        assertEquals(expected, actual)
    }

    @Test
    fun `cycle negative times returns empty sequence`() {
        val expected = emptyList<Char>()
        val actual = "ABC".toList().cycle(times = -1).toList()
        assertEquals(expected, actual)
    }

    @Test
    fun `cycle times 1 returns single iteration`() {
        val expected = listOf('A', 'B', 'C')
        val actual = "ABC".toList().cycle(times = 1).toList()
        assertEquals(expected, actual)
    }

    @Test
    fun `cycle times 3 repeats three times`() {
        val expected = listOf('A', 'B', 'C', 'A', 'B', 'C', 'A', 'B', 'C')
        val actual = "ABC".toList().cycle(times = 3).toList()
        assertEquals(expected, actual)
    }

    @Test
    fun `cycle times on empty iterable returns empty sequence`() {
        val expected = emptyList<Int>()
        val actual = emptyList<Int>().cycle(times = 5).toList()
        assertEquals(expected, actual)
    }

    @Test
    fun `cycle times on single element repeats element`() {
        val expected = listOf('A', 'A', 'A')
        val actual = "A".toList().cycle(times = 3).toList()
        assertEquals(expected, actual)
    }

    @Test
    fun `cycle times starts from the first element on every iteration`() {
        val cycled = "AB".toList().cycle(times = 2)

        val expected = listOf(
            listOf('A', 'B', 'A', 'B'),
            listOf('A', 'B', 'A', 'B'),
        )

        val actual = List(2) { cycled.toList() }
        assertEquals(expected, actual)
    }

    @Test
    fun `cycle times does not read the iterable until iterated`() {
        val source = mutableListOf<Char>()
        val cycled = source.cycle(times = 2)
        source += "AB".toList()

        val expected = listOf('A', 'B', 'A', 'B')
        val actual = cycled.toList()
        assertEquals(expected, actual)
    }

    @Test
    fun `cycle times 2 iterates the iterable twice`() {
        val passes = ArrayDeque(listOf("AB".toList(), "CD".toList()))
        val source = Iterable { passes.removeFirst().iterator() }

        val expected = listOf('A', 'B', 'C', 'D')
        val actual = source.cycle(times = 2).toList()
        assertEquals(expected, actual)
    }

    @Test
    fun `cycle times ends when a later pass over the iterable is empty`() {
        val passes = ArrayDeque(listOf("AB".toList(), emptyList()))
        val source = Iterable { passes.removeFirst().iterator() }

        val expected = listOf('A', 'B')
        val actual = source.cycle(times = 3).toList()
        assertEquals(expected, actual)
    }
}

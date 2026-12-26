package com.github.michaelbull.itertools

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class ProductTest {

    private val twoElements = "AB".toList()
    private val threeElements = "ABC".toList()

    @Test
    fun `product of empty list returns 1 empty product`() {
        val expected = listOf(emptyList<Int>())
        val actual = emptyList<List<Int>>().product().toList()
        assertEquals(expected, actual)
    }

    @Test
    fun `product of 1 list with 3 elements returns 3 products`() {
        val expected = listOf(
            listOf('A'),
            listOf('B'),
            listOf('C'),
        )

        val actual = listOf(
            threeElements
        ).product().toList()

        assertEquals(expected, actual)
    }

    @Test
    fun `product of 2 lists with empty returns empty sequence`() {
        val expected = emptyList<List<Char>>()

        val actual = listOf(
            twoElements,
            emptyList(),
        ).product().toList()

        assertEquals(expected, actual)
    }

    @Test
    fun `product of 2 lists each with 2 elements returns 4 products`() {
        val expected = listOf(
            listOf('A', 'A'),
            listOf('A', 'B'),
            listOf('B', 'A'),
            listOf('B', 'B'),
        )

        val actual = listOf(
            twoElements,
            twoElements,
        ).product().toList()

        assertEquals(expected, actual)
    }

    @Test
    fun `product of 3 lists each with 2 elements returns 8 products`() {
        val expected = listOf(
            listOf('A', 'A', 'A'),
            listOf('A', 'A', 'B'),
            listOf('A', 'B', 'A'),
            listOf('A', 'B', 'B'),
            listOf('B', 'A', 'A'),
            listOf('B', 'A', 'B'),
            listOf('B', 'B', 'A'),
            listOf('B', 'B', 'B'),
        )

        val actual = listOf(
            twoElements,
            twoElements,
            twoElements,
        ).product().toList()

        assertEquals(expected, actual)
    }

    @Test
    fun `product of 2 lists with 2 and 3 elements respectively returns 6 products`() {
        val expected = listOf(
            listOf('A', 'A'),
            listOf('A', 'B'),
            listOf('A', 'C'),
            listOf('B', 'A'),
            listOf('B', 'B'),
            listOf('B', 'C'),
        )

        val actual = listOf(
            twoElements,
            threeElements,
        ).product().toList()

        assertEquals(expected, actual)
    }

    @Test
    fun `product of lists starts from the first product on every iteration`() {
        val products = listOf("AB".toList(), "AB".toList()).product()

        val expected = listOf(
            listOf(listOf('A', 'A'), listOf('A', 'B')),
            listOf(listOf('A', 'A'), listOf('A', 'B')),
        )

        val actual = List(2) { products.take(2).toList() }
        assertEquals(expected, actual)
    }

    @Test
    fun `product of 2 iterables returns pairs in order`() {
        val expected = listOf(
            'A' to 1,
            'A' to 2,
            'A' to 3,
            'B' to 1,
            'B' to 2,
            'B' to 3,
        )

        val actual = "AB".toList().product(listOf(1, 2, 3)).toList()
        assertEquals(expected, actual)
    }

    @Test
    fun `product of empty iterable with iterable returns empty sequence`() {
        val expected = emptyList<Pair<Char, Int>>()
        val actual = emptyList<Char>().product(listOf(1, 2)).toList()
        assertEquals(expected, actual)
    }

    @Test
    fun `product of iterable with empty iterable returns empty sequence`() {
        val expected = emptyList<Pair<Char, Int>>()
        val actual = "AB".toList().product(emptyList<Int>()).toList()
        assertEquals(expected, actual)
    }

    @Test
    fun `product of 2 iterables pairs a null element`() {
        val expected = listOf(
            null to 1,
            'A' to 1,
        )

        val actual = listOf(null, 'A').product(listOf(1)).toList()
        assertEquals(expected, actual)
    }

    @Test
    fun `product of 2 iterables starts from the first pair on every iteration`() {
        val products = "AB".toList().product(listOf(1, 2))

        val expected = listOf(
            listOf('A' to 1, 'A' to 2),
            listOf('A' to 1, 'A' to 2),
        )

        val actual = List(2) { products.take(2).toList() }
        assertEquals(expected, actual)
    }

    @Test
    fun `product of 2 iterables returns elements when hasNext is not called`() {
        val iterator = "AB".toList().product(listOf(1, 2)).iterator()

        val expected = listOf('A' to 1, 'A' to 2, 'B' to 1, 'B' to 2)
        val actual = List(4) { iterator.next() }
        assertEquals(expected, actual)
    }

    @Test
    fun `product of iterable with empty iterable throws when next is called`() {
        val iterator = "AB".toList().product(emptyList<Int>()).iterator()

        assertFailsWith<NoSuchElementException> {
            iterator.next()
        }
    }

    @Test
    fun `product of 3 iterables returns triples in order`() {
        val expected = listOf(
            Triple('A', 1, 'x'),
            Triple('A', 1, 'y'),
            Triple('A', 2, 'x'),
            Triple('A', 2, 'y'),
            Triple('B', 1, 'x'),
            Triple('B', 1, 'y'),
            Triple('B', 2, 'x'),
            Triple('B', 2, 'y'),
        )

        val actual = "AB".toList().product(listOf(1, 2), "xy".toList()).toList()
        assertEquals(expected, actual)
    }

    @Test
    fun `product of empty iterable with 2 iterables returns empty sequence`() {
        val expected = emptyList<Triple<Char, Int, Char>>()
        val actual = emptyList<Char>().product(listOf(1, 2), "xy".toList()).toList()
        assertEquals(expected, actual)
    }

    @Test
    fun `product of iterable with empty first iterable returns empty sequence`() {
        val expected = emptyList<Triple<Char, Int, Char>>()
        val actual = "AB".toList().product(emptyList<Int>(), "xy".toList()).toList()
        assertEquals(expected, actual)
    }

    @Test
    fun `product of iterable with empty second iterable returns empty sequence`() {
        val expected = emptyList<Triple<Char, Int, Char>>()
        val actual = "AB".toList().product(listOf(1, 2), emptyList<Char>()).toList()
        assertEquals(expected, actual)
    }

    @Test
    fun `product of 3 iterables triples a null element`() {
        val expected = listOf(
            Triple(null, null, 'x'),
            Triple(null, 1, 'x'),
            Triple('A', null, 'x'),
            Triple('A', 1, 'x'),
        )

        val actual = listOf(null, 'A').product(listOf(null, 1), listOf('x')).toList()
        assertEquals(expected, actual)
    }

    @Test
    fun `product of 3 iterables starts from the first triple on every iteration`() {
        val products = "AB".toList().product(listOf(1, 2), "xy".toList())

        val expected = listOf(
            listOf(Triple('A', 1, 'x'), Triple('A', 1, 'y'), Triple('A', 2, 'x')),
            listOf(Triple('A', 1, 'x'), Triple('A', 1, 'y'), Triple('A', 2, 'x')),
        )

        val actual = List(2) { products.take(3).toList() }
        assertEquals(expected, actual)
    }

    @Test
    fun `product of 3 iterables returns elements when hasNext is not called`() {
        val iterator = "AB".toList().product(listOf(1, 2), listOf('x')).iterator()

        val expected = listOf(Triple('A', 1, 'x'), Triple('A', 2, 'x'), Triple('B', 1, 'x'), Triple('B', 2, 'x'))
        val actual = List(4) { iterator.next() }
        assertEquals(expected, actual)
    }

    @Test
    fun `product of iterable with empty second iterable throws when next is called`() {
        val iterator = "AB".toList().product(listOf(1, 2), emptyList<Char>()).iterator()

        assertFailsWith<NoSuchElementException> {
            iterator.next()
        }
    }
}

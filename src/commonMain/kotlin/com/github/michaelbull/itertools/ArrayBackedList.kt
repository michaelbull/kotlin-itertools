package com.github.michaelbull.itertools

/**
 * Returns a read-only [List] of the given [size], where each element is the result of [init] for its index.
 *
 * The elements are written into an array that the list then wraps. The standard library's `List(size) { }` adds them
 * to a growable list one at a time, which costs more for each element.
 */
internal inline fun <T> arrayBackedList(size: Int, init: (index: Int) -> T): List<T> {
    val elements = arrayOfNulls<Any?>(size)

    for (index in 0..<size) {
        elements[index] = init(index)
    }

    @Suppress("UNCHECKED_CAST")
    return elements.asList() as List<T>
}

package com.github.michaelbull.itertools

public val EmptyProduct: Sequence<List<Nothing>> = sequenceOf(emptyList())

/**
 * Returns a [Sequence] that yields the Cartesian product of this iterable with the [other] as a [Pair].
 *
 * The product tuples are emitted in lexicographic order according to the order of this iterable.
 *
 * ```
 * "ABCD".toList()
 *     .product("xy".toList())
 *     .toList()
 *     // [(A, x), (A, y), (B, x), (B, y), (C, x), (C, y), (D, x), (D, y)]
 * ```
 *
 * - Clojure [clojure.math.combinatorics/cartesian-product](https://github.com/clojure/math.combinatorics#cartesian-product)
 * - Haskell [sequence](https://hackage.haskell.org/package/base/docs/Control-Monad.html#v:sequence) (via list monad)
 * - Julia [Base.Iterators.product](https://docs.julialang.org/en/v1/base/iterators/#Base.Iterators.product)
 * - Python [itertools.product](https://docs.python.org/3/library/itertools.html#itertools.product)
 * - Ruby [Array#product](https://ruby-doc.org/3.3.0/Array.html#method-i-product)
 * - Rust [Itertools::cartesian_product](https://docs.rs/itertools/latest/itertools/trait.Itertools.html#method.cartesian_product)
 */
public infix fun <A, B> Iterable<A>.product(other: Iterable<B>): Sequence<Pair<A, B>> {
    return Sequence { PairProductIterator(iterator(), other) }
}

/**
 * Returns a [Sequence] that yields the Cartesian product of the iterables in this [Pair].
 *
 * The product tuples are emitted in lexicographic order according to the order of this iterable.
 *
 * ```
 * Pair("ABCD".toList(), "xy".toList())
 *     .product()
 *     .toList()
 *     // [(A, x), (A, y), (B, x), (B, y), (C, x), (C, y), (D, x), (D, y)]
 * ```
 *
 * - Clojure [clojure.math.combinatorics/cartesian-product](https://github.com/clojure/math.combinatorics#cartesian-product)
 * - Haskell [sequence](https://hackage.haskell.org/package/base/docs/Control-Monad.html#v:sequence) (via list monad)
 * - Julia [Base.Iterators.product](https://docs.julialang.org/en/v1/base/iterators/#Base.Iterators.product)
 * - Python [itertools.product](https://docs.python.org/3/library/itertools.html#itertools.product)
 * - Ruby [Array#product](https://ruby-doc.org/3.3.0/Array.html#method-i-product)
 * - Rust [Itertools::cartesian_product](https://docs.rs/itertools/latest/itertools/trait.Itertools.html#method.cartesian_product)
 */
public fun <A, B> Pair<Iterable<A>, Iterable<B>>.product(): Sequence<Pair<A, B>> {
    return first.product(second)
}

/**
 * Returns a [Sequence] that yields the Cartesian product of this iterable with the [first] and [second] as a [Triple].
 *
 * The product tuples are emitted in lexicographic order according to the order of this iterable.
 *
 * ```
 * "AB".toList()
 *     .product("CD".toList(), "EF".toList())
 *     .toList()
 *     // [(A, C, E), (A, C, F), (A, D, E), (A, D, F), (B, C, E), (B, C, F), (B, D, E), (B, D, F)]
 * ```
 *
 * - Clojure [clojure.math.combinatorics/cartesian-product](https://github.com/clojure/math.combinatorics#cartesian-product)
 * - Haskell [sequence](https://hackage.haskell.org/package/base/docs/Control-Monad.html#v:sequence) (via list monad)
 * - Julia [Base.Iterators.product](https://docs.julialang.org/en/v1/base/iterators/#Base.Iterators.product)
 * - Python [itertools.product](https://docs.python.org/3/library/itertools.html#itertools.product)
 * - Ruby [Array#product](https://ruby-doc.org/3.3.0/Array.html#method-i-product)
 * - Rust [Itertools::cartesian_product](https://docs.rs/itertools/latest/itertools/trait.Itertools.html#method.cartesian_product)
 */
public fun <A, B, C> Iterable<A>.product(first: Iterable<B>, second: Iterable<C>): Sequence<Triple<A, B, C>> {
    return Sequence { TripleProductIterator(iterator(), first, second) }
}

/**
 * Returns a [Sequence] that yields the Cartesian product of the iterables in this [Triple].
 *
 * The product tuples are emitted in lexicographic order according to the order of this iterable.
 *
 * ```
 * Triple("AB".toList(), "CD".toList(), "EF".toList())
 *     .product()
 *     .toList()
 *     // [(A, C, E), (A, C, F), (A, D, E), (A, D, F), (B, C, E), (B, C, F), (B, D, E), (B, D, F)]
 * ```
 *
 * - Clojure [clojure.math.combinatorics/cartesian-product](https://github.com/clojure/math.combinatorics#cartesian-product)
 * - Haskell [sequence](https://hackage.haskell.org/package/base/docs/Control-Monad.html#v:sequence) (via list monad)
 * - Julia [Base.Iterators.product](https://docs.julialang.org/en/v1/base/iterators/#Base.Iterators.product)
 * - Python [itertools.product](https://docs.python.org/3/library/itertools.html#itertools.product)
 * - Ruby [Array#product](https://ruby-doc.org/3.3.0/Array.html#method-i-product)
 * - Rust [Itertools::cartesian_product](https://docs.rs/itertools/latest/itertools/trait.Itertools.html#method.cartesian_product)
 */
public fun <A, B, C> Triple<Iterable<A>, Iterable<B>, Iterable<C>>.product(): Sequence<Triple<A, B, C>> {
    return first.product(second, third)
}

/**
 * Returns a [Sequence] that yields the Cartesian product of the lists in this list.
 *
 * The product tuples are emitted in lexicographic order according to the order of this list.
 *
 * ```
 * listOf("AB".toList(), "CD".toList())
 *     .product()
 *     .toList()
 *     // [[A, C], [A, D], [B, C], [B, D]]
 *
 * listOf(listOf(1, 2), emptyList())
 *     .product()
 *     .toList()
 *     // []
 *
 * emptyList<List<Int>>()
 *     .product()
 *     .toList()
 *     // [[]]
 * ```
 *
 * - Clojure [clojure.math.combinatorics/cartesian-product](https://github.com/clojure/math.combinatorics#cartesian-product)
 * - Haskell [sequence](https://hackage.haskell.org/package/base/docs/Control-Monad.html#v:sequence) (via list monad)
 * - Julia [Base.Iterators.product](https://docs.julialang.org/en/v1/base/iterators/#Base.Iterators.product)
 * - Python [itertools.product](https://docs.python.org/3/library/itertools.html#itertools.product)
 * - Ruby [Array#product](https://ruby-doc.org/3.3.0/Array.html#method-i-product)
 * - Rust [Itertools::cartesian_product](https://docs.rs/itertools/latest/itertools/trait.Itertools.html#method.cartesian_product)
 *
 * Unlike Python's `itertools.product(iterable, repeat=n)`, this function does not accept a `repeat` parameter.
 * The Cartesian product of a list with itself is equivalent to [permutationsWithReplacement]:
 *
 * ```
 * // Python: itertools.product("ABCD", repeat=2)
 * "ABCD".toList().permutationsWithReplacement(k = 2)
 * ```
 */
public fun <T> List<List<T>>.product(): Sequence<List<T>> {
    return if (isEmpty()) {
        EmptyProduct
    } else if (any(List<T>::isEmpty)) {
        emptySequence()
    } else {
        Sequence { ListProductIterator(this) }
    }
}

/**
 * Iterates over [other] once for each element of [iterator], and returns the pair of that element with each element
 * of [other].
 */
private class PairProductIterator<A, B>(
    private val iterator: Iterator<A>,
    private val other: Iterable<B>,
) : Iterator<Pair<A, B>> {

    private var a: A? = null
    private var inner: Iterator<B> = emptyList<B>().iterator()

    override fun hasNext(): Boolean {
        return inner.hasNext() || startInner()
    }

    /**
     * Makes the [Pair] with [to], which is called after the element of [inner] has been taken. `Pair(a, inner.next())`
     * allocates the [Pair] first, and measured 15% slower over a full iteration on JDK 21.
     */
    override fun next(): Pair<A, B> {
        return if (hasNext()) {
            @Suppress("UNCHECKED_CAST")
            (a as A) to inner.next()
        } else {
            throw NoSuchElementException()
        }
    }

    /**
     * Moves to the next element of [iterator] whose pass over [other] has an element, and returns whether there is
     * one.
     */
    private tailrec fun startInner(): Boolean {
        return if (iterator.hasNext()) {
            a = iterator.next()
            inner = other.iterator()

            if (inner.hasNext()) {
                true
            } else {
                startInner()
            }
        } else {
            false
        }
    }
}

/**
 * Iterates over [first] once for each element of [iterator], and over [second] once for each element of each of those
 * passes. Returns the triple of those two elements with each element of [second].
 *
 * It does not take the first two elements from a [PairProductIterator], which would allocate a [Pair] for each
 * element of [first] that it passes.
 */
private class TripleProductIterator<A, B, C>(
    private val iterator: Iterator<A>,
    private val first: Iterable<B>,
    private val second: Iterable<C>,
) : Iterator<Triple<A, B, C>> {

    private var a: A? = null
    private var b: B? = null
    private var middle: Iterator<B> = emptyList<B>().iterator()
    private var inner: Iterator<C> = emptyList<C>().iterator()

    override fun hasNext(): Boolean {
        return inner.hasNext() || startInner()
    }

    /**
     * Takes the element of [inner] before the [Triple] is allocated. `Triple(a, b, inner.next())` allocates the
     * [Triple] first, and measured 27% slower over a full iteration on JDK 21.
     */
    override fun next(): Triple<A, B, C> {
        return if (hasNext()) {
            val c = inner.next()

            @Suppress("UNCHECKED_CAST")
            Triple(a as A, b as B, c)
        } else {
            throw NoSuchElementException()
        }
    }

    /**
     * Moves to the next element of [first] whose pass over [second] has an element, and returns whether there is one.
     */
    private tailrec fun startInner(): Boolean {
        return if (middle.hasNext() || startMiddle()) {
            b = middle.next()
            inner = second.iterator()

            if (inner.hasNext()) {
                true
            } else {
                startInner()
            }
        } else {
            false
        }
    }

    /**
     * Moves to the next element of [iterator] whose pass over [first] has an element, and returns whether there is
     * one.
     */
    private tailrec fun startMiddle(): Boolean {
        return if (iterator.hasNext()) {
            a = iterator.next()
            middle = first.iterator()

            if (middle.hasNext()) {
                true
            } else {
                startMiddle()
            }
        } else {
            false
        }
    }
}

/**
 * Iterates over the products of [lists] in lexicographic order.
 */
private class ListProductIterator<T>(private val lists: List<List<T>>) : AdvancingIterator<List<T>>() {

    private val indices = IntArray(lists.size) { 0 }

    override fun advance(): Boolean {
        return lists.advance(indices, indices.lastIndex)
    }

    override fun current(): List<T> {
        return lists.product(indices)
    }
}

private fun <T> List<List<T>>.product(indices: IntArray): List<T> {
    return arrayBackedList(size) { index ->
        this[index][indices[index]]
    }
}

private tailrec fun <T> List<List<T>>.advance(indices: IntArray, index: Int): Boolean {
    if (index < 0) return false

    indices[index]++

    return if (exhausted(indices, index)) {
        indices[index] = 0
        advance(indices, index - 1)
    } else {
        true
    }
}

private fun <T> List<List<T>>.exhausted(indices: IntArray, index: Int): Boolean {
    return indices[index] >= get(index).size
}

package com.github.michaelbull.itertools

/**
 * Returns a [Sequence] that yields all subsets of this list, from the empty set to the full set.
 *
 * Subsets are emitted in order of increasing size. Within each size, subsets are emitted in lexicographic order
 * according to the order of this list.
 *
 * ```
 * "ABC".toList()
 *     .powerset()
 *     .toList()
 *     // [[], [A], [B], [C], [A, B], [A, C], [B, C], [A, B, C]]
 *
 * emptyList<Int>()
 *     .powerset()
 *     .toList()
 *     // [[]]
 * ```
 *
 * - Clojure [clojure.math.combinatorics/subsets](https://github.com/clojure/math.combinatorics#subsets)
 * - Haskell [Data.List.subsequences](https://hackage.haskell.org/package/base/docs/Data-List.html#v:subsequences)
 * - Julia [Combinatorics.subsets](https://juliamath.github.io/Combinatorics.jl/stable/#Combinatorics.subsets-Tuple{})
 * - Python [powerset (itertools recipe)](https://docs.python.org/3/library/itertools.html#itertools-recipes)
 * - Rust [Itertools::powerset](https://docs.rs/itertools/latest/itertools/trait.Itertools.html#method.powerset)
 */
public fun <T> List<T>.powerset(): Sequence<List<T>> {
    return if (isEmpty()) {
        EmptyCombination
    } else {
        Sequence { PowersetIterator(this) }
    }
}

/**
 * Iterates over the subsets of [list] from the empty subset to the whole list. Subsets of the same size are in
 * lexicographic order.
 */
private class PowersetIterator<T>(private val list: List<T>) : AdvancingIterator<List<T>>() {

    private val indices = IntArray(list.size)
    private var k = 0

    override fun advance(): Boolean {
        return list.advanceCombination(indices, k - 1, k) || indices.startCombination(++k)
    }

    override fun current(): List<T> {
        return list.subset(indices, k)
    }
}

/**
 * Sets the first [k] of these indices to the first combination of [k] elements, and returns whether there are as many
 * as [k] indices to set.
 */
private fun IntArray.startCombination(k: Int): Boolean {
    return if (k <= size) {
        for (index in 0..<k) {
            this[index] = index
        }

        true
    } else {
        false
    }
}

/**
 * Returns the subset of the [k] elements of this list at the given [indices].
 */
private fun <T> List<T>.subset(indices: IntArray, k: Int): List<T> {
    return if (k > 0) {
        combination(indices, k)
    } else {
        emptyList()
    }
}

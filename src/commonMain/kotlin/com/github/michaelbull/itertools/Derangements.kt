package com.github.michaelbull.itertools

private const val UNASSIGNED = -1

/**
 * Returns a [Sequence] that yields [k]-sized [List] derangements of elements from this list.
 *
 * A derangement is a permutation where no element appears in its original position. Elements are treated as unique
 * based on their position, not their value, so equal elements may take each other's positions. The derangement tuples
 * are emitted in lexicographic order according to the order of this list.
 *
 * ```
 * "ABC".toList()
 *     .derangements()
 *     .toList()
 *     // [[B, C, A], [C, A, B]]
 *
 * "ABCD".toList()
 *     .derangements(k = 2)
 *     .toList()
 *     // [[B, A], [B, C], [B, D], [C, A], [C, D], [D, A], [D, C]]
 *
 * "AAB".toList()
 *     .derangements()
 *     .toList()
 *     // [[A, B, A], [B, A, A]]
 *
 * emptyList<Int>()
 *     .derangements()
 *     .toList()
 *     // [[]]
 * ```
 *
 * - Haskell [Math.Combinat.Permutations.derangements](https://hackage.haskell.org/package/combinat/docs/Math-Combinat-Permutations.html#v:derangements)
 * - Python [derangements (itertools recipe)](https://docs.python.org/3/library/itertools.html#itertools-recipes)
 *
 * @throws IllegalArgumentException if [k] is negative.
 */
public fun <T> List<T>.derangements(k: Int = size): Sequence<List<T>> {
    require(k >= 0) { "k must be non-negative, but was $k" }

    return if (k == 0) {
        EmptyPermutation
    } else if (size < k) {
        emptySequence()
    } else {
        Sequence {
            val indices = IntArray(k) { UNASSIGNED }
            val used = BooleanArray(size)

            if (advanceDerangement(indices, used, position = 0)) {
                DerangementIterator(this, indices, used)
            } else {
                emptyList<List<T>>().iterator()
            }
        }
    }
}

/**
 * Iterates over the derangements of [list] in lexicographic order, from the one that [indices] and [used] hold.
 */
private class DerangementIterator<T>(
    private val list: List<T>,
    private val indices: IntArray,
    private val used: BooleanArray,
) : AdvancingIterator<List<T>>() {

    override fun advance(): Boolean {
        return advanceDerangement(indices, used, position = indices.lastIndex)
    }

    override fun current(): List<T> {
        return list.permutation(indices, indices.size)
    }
}

/**
 * Moves [indices] to the next arrangement, in lexicographic order, in which no position holds its own index. Returns
 * `false` when there is no such arrangement.
 *
 * [used] marks the indices that a position holds. [position] is where the search resumes: it takes its next free
 * index, and the search moves on to fill the positions after it. When it has no free index left, the search steps back
 * to the position before it. A prefix that contains a fixed point is therefore never extended.
 */
private tailrec fun advanceDerangement(indices: IntArray, used: BooleanArray, position: Int): Boolean {
    return if (position >= 0) {
        val previous = indices[position]

        if (previous != UNASSIGNED) {
            used[previous] = false
        }

        val next = nextFreeIndex(used, position, after = previous)

        indices[position] = next

        if (next != UNASSIGNED) {
            used[next] = true

            if (position < indices.lastIndex) {
                advanceDerangement(indices, used, position + 1)
            } else {
                true
            }
        } else {
            advanceDerangement(indices, used, position - 1)
        }
    } else {
        false
    }
}

/**
 * Returns the first index greater than [after] that no position holds and that is not [position] itself, or
 * [UNASSIGNED] if there is none.
 */
private fun nextFreeIndex(used: BooleanArray, position: Int, after: Int): Int {
    var candidate = after + 1

    while (candidate < used.size && (used[candidate] || candidate == position)) {
        candidate++
    }

    return if (candidate < used.size) {
        candidate
    } else {
        UNASSIGNED
    }
}

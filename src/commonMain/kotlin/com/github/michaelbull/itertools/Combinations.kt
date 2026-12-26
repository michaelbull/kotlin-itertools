package com.github.michaelbull.itertools

public val EmptyCombination: Sequence<List<Nothing>> = sequenceOf(emptyList())

/**
 * Returns a [Sequence] that yields [k]-sized [List] combinations of elements from this list.
 *
 * Like [combinationsWithReplacement], elements are treated as unique based on their position, not their value, and
 * the combination tuples are emitted in lexicographic order according to the order of this list.
 *
 * Unlike [combinationsWithReplacement], each element may appear at most once per combination.
 *
 * ```
 * "ABC".toList()
 *     .combinations(k = 2)
 *     .toList()
 *     // [[A, B], [A, C], [B, C]]
 *
 * listOf(1, 2, 3)
 *     .combinations(k = 0)
 *     .toList()
 *     // [[]]
 *
 * emptyList<Int>()
 *     .combinations()
 *     .toList()
 *     // [[]]
 * ```
 *
 * - Clojure [clojure.math.combinatorics/combinations](https://github.com/clojure/math.combinatorics#combinations)
 * - Julia [Combinatorics.combinations](https://juliamath.github.io/Combinatorics.jl/stable/#Combinatorics.combinations)
 * - Python [itertools.combinations](https://docs.python.org/3/library/itertools.html#itertools.combinations)
 * - Ruby [Array#combination](https://ruby-doc.org/3.3.0/Array.html#method-i-combination)
 * - Rust [Itertools::combinations](https://docs.rs/itertools/latest/itertools/trait.Itertools.html#method.combinations)
 * - Scala [SeqOps.combinations](https://www.scala-lang.org/api/current/scala/collection/SeqOps.html#combinations(n:Int):Iterator[C])
 * - Swift [combinations(ofCount:)](https://github.com/apple/swift-algorithms/blob/main/Guides/Combinations.md)
 *
 * @throws IllegalArgumentException if [k] is negative.
 */
public fun <T> List<T>.combinations(k: Int = size): Sequence<List<T>> {
    return if (k == 0) {
        EmptyCombination
    } else {
        combinations(
            k = k,
            combination = ::combination,
        )
    }
}

/**
 * Returns a [Sequence] that yields [Pair] combinations from this list.
 *
 * Like [pairCombinationsWithReplacement], elements are treated as unique based on their position, not their value,
 * and the combination tuples are emitted in lexicographic order according to the order of this list.
 *
 * Unlike [pairCombinationsWithReplacement], each element may appear at most once per combination.
 *
 * ```
 * "ABC".toList()
 *     .pairCombinations()
 *     .toList()
 *     // [(A, B), (A, C), (B, C)]
 * ```
 *
 * - Clojure [clojure.math.combinatorics/combinations](https://github.com/clojure/math.combinatorics#combinations)
 * - Julia [Combinatorics.combinations](https://juliamath.github.io/Combinatorics.jl/stable/#Combinatorics.combinations)
 * - Python [itertools.combinations](https://docs.python.org/3/library/itertools.html#itertools.combinations)
 * - Ruby [Array#combination](https://ruby-doc.org/3.3.0/Array.html#method-i-combination)
 * - Rust [Itertools::combinations](https://docs.rs/itertools/latest/itertools/trait.Itertools.html#method.combinations)
 * - Scala [SeqOps.combinations](https://www.scala-lang.org/api/current/scala/collection/SeqOps.html#combinations(n:Int):Iterator[C])
 * - Swift [combinations(ofCount:)](https://github.com/apple/swift-algorithms/blob/main/Guides/Combinations.md)
 */
public fun <T> List<T>.pairCombinations(): Sequence<Pair<T, T>> {
    return combinations(
        k = 2,
        combination = ::pairCombination,
    )
}

/**
 * Returns a [Sequence] that yields [Triple] combinations from this list.
 *
 * Like [tripleCombinationsWithReplacement], elements are treated as unique based on their position, not their value,
 * and the combination tuples are emitted in lexicographic order according to the order of this list.
 *
 * Unlike [tripleCombinationsWithReplacement], each element may appear at most once per combination.
 *
 * ```
 * "ABC".toList()
 *     .tripleCombinations()
 *     .toList()
 *     // [(A, B, C)]
 * ```
 *
 * - Clojure [clojure.math.combinatorics/combinations](https://github.com/clojure/math.combinatorics#combinations)
 * - Julia [Combinatorics.combinations](https://juliamath.github.io/Combinatorics.jl/stable/#Combinatorics.combinations)
 * - Python [itertools.combinations](https://docs.python.org/3/library/itertools.html#itertools.combinations)
 * - Ruby [Array#combination](https://ruby-doc.org/3.3.0/Array.html#method-i-combination)
 * - Rust [Itertools::combinations](https://docs.rs/itertools/latest/itertools/trait.Itertools.html#method.combinations)
 * - Scala [SeqOps.combinations](https://www.scala-lang.org/api/current/scala/collection/SeqOps.html#combinations(n:Int):Iterator[C])
 * - Swift [combinations(ofCount:)](https://github.com/apple/swift-algorithms/blob/main/Guides/Combinations.md)
 */
public fun <T> List<T>.tripleCombinations(): Sequence<Triple<T, T, T>> {
    return combinations(
        k = 3,
        combination = ::tripleCombination,
    )
}

/**
 * Returns a [k]-sized [List] combination from this list at the given [indices].
 *
 * @throws IllegalArgumentException if [k] is not positive.
 */
public fun <T> List<T>.combination(indices: IntArray, k: Int): List<T> {
    require(k > 0) { "k must be positive, but was $k" }

    return arrayBackedList(k) { index ->
        get(indices[index])
    }
}

/**
 * Returns a [Pair] combination from this list at the given [indices].
 *
 * @throws IllegalArgumentException if [k] is not `2`.
 */
public fun <T> List<T>.pairCombination(indices: IntArray, k: Int): Pair<T, T> {
    require(k == 2) { "k must be 2, but was $k" }

    val (first, second) = indices

    return Pair(
        first = get(first),
        second = get(second),
    )
}

/**
 * Returns a [Triple] combination from this list at the given [indices].
 *
 * @throws IllegalArgumentException if [k] is not `3`.
 */
public fun <T> List<T>.tripleCombination(indices: IntArray, k: Int): Triple<T, T, T> {
    require(k == 3) { "k must be 3, but was $k" }

    val (first, second, third) = indices

    return Triple(
        first = get(first),
        second = get(second),
        third = get(third),
    )
}

public typealias CombinationTransform<V> = (indices: IntArray, k: Int) -> V

/**
 * Returns a [Sequence] that yields [k]-sized combinations of elements from this list, using the provided
 * [combination] function to transform each combination's [indices] into [V].
 *
 * Like [combinationsWithReplacement], elements are treated as unique based on their position, not their value, and
 * the combination tuples are emitted in lexicographic order according to the order of this list.
 *
 * Unlike [combinationsWithReplacement], each element may appear at most once per combination.
 *
 * - Clojure [clojure.math.combinatorics/combinations](https://github.com/clojure/math.combinatorics#combinations)
 * - Julia [Combinatorics.combinations](https://juliamath.github.io/Combinatorics.jl/stable/#Combinatorics.combinations)
 * - Python [itertools.combinations](https://docs.python.org/3/library/itertools.html#itertools.combinations)
 * - Ruby [Array#combination](https://ruby-doc.org/3.3.0/Array.html#method-i-combination)
 * - Rust [Itertools::combinations](https://docs.rs/itertools/latest/itertools/trait.Itertools.html#method.combinations)
 * - Scala [SeqOps.combinations](https://www.scala-lang.org/api/current/scala/collection/SeqOps.html#combinations(n:Int):Iterator[C])
 * - Swift [combinations(ofCount:)](https://github.com/apple/swift-algorithms/blob/main/Guides/Combinations.md)
 *
 * @throws IllegalArgumentException if [k] is negative.
 */
public inline fun <T, V> List<T>.combinations(
    k: Int = size,
    crossinline combination: CombinationTransform<V>,
): Sequence<V> {
    require(k >= 0) { "k must be non-negative, but was $k" }

    return if (size < k) {
        emptySequence()
    } else {
        Sequence {
            CombinationIterator(this, k) { indices ->
                combination(indices, k)
            }
        }
    }
}

/**
 * Iterates over the [k]-sized combinations of [list] in lexicographic order, and returns the [combination] of the
 * indices of each.
 */
@PublishedApi
internal class CombinationIterator<T, V>(
    private val list: List<T>,
    private val k: Int,
    private val combination: (indices: IntArray) -> V,
) : AdvancingIterator<V>() {

    private val indices = IntArray(k) { it }

    override fun advance(): Boolean {
        return list.advanceCombination(indices, k - 1, k)
    }

    override fun current(): V {
        return combination(indices)
    }
}

@PublishedApi
internal tailrec fun <T> List<T>.advanceCombination(indices: IntArray, index: Int, k: Int): Boolean {
    if (index < 0) return false

    return if (exhaustedCombination(indices, index, k)) {
        advanceCombination(indices, index - 1, k)
    } else {
        indices[index]++
        indices.resetCombinationTail(index + 1, k)
        true
    }
}

@PublishedApi
internal fun <T> List<T>.exhaustedCombination(indices: IntArray, index: Int, k: Int): Boolean {
    return indices[index] == index + size - k
}

@PublishedApi
internal fun IntArray.resetCombinationTail(fromIndex: Int, toIndex: Int) {
    for (i in fromIndex..<toIndex) {
        this[i] = this[i - 1] + 1
    }
}

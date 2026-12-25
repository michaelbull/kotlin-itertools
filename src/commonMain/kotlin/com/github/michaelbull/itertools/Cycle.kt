package com.github.michaelbull.itertools

/**
 * Returns a [Sequence] that yields elements from this iterable repeatedly, cycling back to the start after reaching
 * the end.
 *
 * The returned sequence is infinite. If a pass over this iterable yields no elements, the sequence ends, so an empty
 * iterable yields an empty sequence.
 *
 * ```
 * "ABC".toList()
 *     .cycle()
 *     .take(7)
 *     .toList()
 *     // [A, B, C, A, B, C, A]
 *
 * emptyList<Int>()
 *     .cycle()
 *     .toList()
 *     // []
 * ```
 *
 * - Clojure [clojure.core/cycle](https://clojuredocs.org/clojure.core/cycle)
 * - Elixir [Stream.cycle](https://hexdocs.pm/elixir/Stream.html#cycle/1)
 * - Haskell [Prelude.cycle](https://hackage.haskell.org/package/base/docs/Prelude.html#v:cycle)
 * - Python [itertools.cycle](https://docs.python.org/3/library/itertools.html#itertools.cycle)
 * - Ruby [Array#cycle](https://ruby-doc.org/3.3.0/Array.html#method-i-cycle)
 * - Rust [Iterator::cycle](https://doc.rust-lang.org/std/iter/trait.Iterator.html#method.cycle)
 * - Swift [cycled()](https://github.com/apple/swift-algorithms/blob/main/Guides/Cycle.md)
 */
public fun <T> Iterable<T>.cycle(): Sequence<T> {
    return Sequence { CycleIterator(this) }
}

/**
 * Returns a [Sequence] that yields elements from this iterable repeatedly for the specified number of [times],
 * cycling back to the start after reaching the end.
 *
 * A [times] value of zero or less yields an empty sequence. If a pass over this iterable yields no elements, the
 * sequence ends, so an empty iterable yields an empty sequence.
 *
 * ```
 * "ABC".toList()
 *     .cycle(times = 3)
 *     .toList()
 *     // [A, B, C, A, B, C, A, B, C]
 *
 * "ABC".toList()
 *     .cycle(times = 0)
 *     .toList()
 *     // []
 * ```
 *
 * - Ruby [Array#cycle](https://ruby-doc.org/3.3.0/Array.html#method-i-cycle)
 * - Swift [cycled(times:)](https://github.com/apple/swift-algorithms/blob/main/Guides/Cycle.md)
 */
public fun <T> Iterable<T>.cycle(times: Int): Sequence<T> {
    return if (times <= 0) {
        emptySequence()
    } else {
        Sequence { CycleIterator(LimitedIterable(this, times)) }
    }
}

/**
 * Iterates over [iterable] again each time a pass over it ends, until a pass has no elements.
 */
private class CycleIterator<T>(private val iterable: Iterable<T>) : Iterator<T> {

    private var pass: Iterator<T> = emptyList<T>().iterator()
    private var ended = false

    override fun hasNext(): Boolean {
        return pass.hasNext() || startPass()
    }

    override fun next(): T {
        return if (hasNext()) {
            pass.next()
        } else {
            throw NoSuchElementException()
        }
    }

    /**
     * Starts the next pass over [iterable] and returns whether it has an element.
     *
     * A pass with no elements ends the iteration for good. That pass is not kept, because its [Iterator.hasNext] may
     * return `true` again if [iterable] gains elements later.
     */
    private fun startPass(): Boolean {
        return if (ended) {
            false
        } else {
            pass = iterable.iterator()

            if (pass.hasNext()) {
                true
            } else {
                pass = emptyList<T>().iterator()
                ended = true
                false
            }
        }
    }
}

/**
 * An [Iterable] that iterates over [iterable] the first [remaining] times it is iterated, and has no elements after
 * that.
 */
private class LimitedIterable<T>(private val iterable: Iterable<T>, private var remaining: Int) : Iterable<T> {

    override fun iterator(): Iterator<T> {
        return if (remaining > 0) {
            remaining--
            iterable.iterator()
        } else {
            emptyList<T>().iterator()
        }
    }
}

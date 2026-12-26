package com.github.michaelbull.itertools

/**
 * An [Iterator] over the values that [current] reads from a state that [advance] changes in place.
 *
 * The first element is [current] of the state as it is when the iterator is created. Each later element is [current]
 * of the state after a call to [advance] has returned `true`. The iteration ends when [advance] returns `false`, and
 * [advance] is not called again after that.
 *
 * [advance] is called when the next element is asked for, not when an element is returned. The state therefore still
 * holds the values of the last element returned until [hasNext] or [next] is called again.
 *
 * A subclass holds the state, and leaves the work on it to top-level functions that take the state as arguments. As a
 * member of the subclass, a function takes the iterator itself. Where the JIT compiler did not inline such a member,
 * a full iteration measured up to 23% slower on JDK 21.
 */
@PublishedApi
internal abstract class AdvancingIterator<V> : Iterator<V> {

    private var consumed = false
    private var ended = false

    /**
     * Moves the state on to its next value, and returns whether it had a next value to move on to.
     */
    protected abstract fun advance(): Boolean

    /**
     * Returns the element for the state as it is now.
     */
    protected abstract fun current(): V

    final override fun hasNext(): Boolean {
        if (consumed) {
            consumed = false
            ended = !advance()
        }

        return !ended
    }

    final override fun next(): V {
        return if (hasNext()) {
            consumed = true
            current()
        } else {
            throw NoSuchElementException()
        }
    }
}

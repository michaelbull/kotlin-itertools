package com.github.michaelbull.itertools

/**
 * Returns an [Iterator] over the values that [current] reads from a state that [advance] changes in place.
 *
 * The first element is [current] of the state as it is when this function is called. Each later element is [current]
 * of the state after a call to [advance] has returned `true`. The iteration ends when [advance] returns `false`, and
 * [advance] is not called again after that.
 *
 * [advance] is called when the next element is asked for, not when an element is returned. The state therefore still
 * holds the values of the last element returned until [Iterator.hasNext] or [Iterator.next] is called again.
 */
@PublishedApi
internal inline fun <V> advancingIterator(
    crossinline advance: () -> Boolean,
    crossinline current: () -> V,
): Iterator<V> {
    return object : Iterator<V> {

        private var consumed = false
        private var ended = false

        override fun hasNext(): Boolean {
            if (consumed) {
                consumed = false
                ended = !advance()
            }

            return !ended
        }

        override fun next(): V {
            return if (hasNext()) {
                consumed = true
                current()
            } else {
                throw NoSuchElementException()
            }
        }
    }
}

package com.github.andreyasadchy.xtra.ui.tv

/**
 * TV D-pad edges for grids and horizontal rows.
 *
 * Adapter index 0 is the start of a row, which is the visual left edge in LTR and the visual
 * right edge in RTL. The side menu opens only from the visual left edge.
 */
object TvDpadFocus {

    fun columnOf(position: Int, spanCount: Int, spanIndex: Int = -1): Int {
        val span = spanCount.coerceAtLeast(1)
        if (spanIndex in 0 until span) {
            return spanIndex
        }
        if (position < 0) {
            return 0
        }
        return position % span
    }

    /** True when [column] is the visual leftmost column of a grid. */
    fun isAtVisualLeftEdge(column: Int, spanCount: Int, isRtl: Boolean): Boolean {
        val span = spanCount.coerceAtLeast(1)
        if (span <= 1) {
            return true
        }
        return if (isRtl) column >= span - 1 else column <= 0
    }

    /** True when [column] is the visual rightmost column of a grid. */
    fun isAtVisualRightEdge(column: Int, spanCount: Int, isRtl: Boolean): Boolean {
        val span = spanCount.coerceAtLeast(1)
        if (span <= 1) {
            return true
        }
        return if (isRtl) column <= 0 else column >= span - 1
    }

    /**
     * Next adapter position when moving visually left in a vertical grid, or null when already
     * at the visual left edge or there is no neighbour in that direction.
     */
    fun positionAfterMoveLeft(position: Int, itemCount: Int, spanCount: Int, isRtl: Boolean, spanIndex: Int = -1): Int? {
        if (position < 0 || itemCount <= 0) {
            return null
        }
        val span = spanCount.coerceAtLeast(1)
        val column = columnOf(position, span, spanIndex)
        if (isAtVisualLeftEdge(column, span, isRtl)) {
            return null
        }
        val target = if (isRtl) position + 1 else position - 1
        return target.takeIf { it in 0 until itemCount }
    }

    /**
     * Next adapter position when moving visually right in a vertical grid, or null when already
     * at the visual right edge or there is no neighbour in that direction.
     */
    fun positionAfterMoveRight(position: Int, itemCount: Int, spanCount: Int, isRtl: Boolean, spanIndex: Int = -1): Int? {
        if (position < 0 || itemCount <= 0) {
            return null
        }
        val span = spanCount.coerceAtLeast(1)
        val column = columnOf(position, span, spanIndex)
        if (isAtVisualRightEdge(column, span, isRtl)) {
            return null
        }
        val target = if (isRtl) position - 1 else position + 1
        return target.takeIf { it in 0 until itemCount }
    }

    /** Left on a horizontal row opens the side menu only from the visual leftmost item. */
    fun shouldOpenMenuOnRowLeft(index: Int, itemCount: Int, isRtl: Boolean): Boolean {
        if (itemCount <= 1) {
            return true
        }
        return if (isRtl) index >= itemCount - 1 else index <= 0
    }
}

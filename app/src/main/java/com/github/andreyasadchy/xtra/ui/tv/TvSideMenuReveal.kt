package com.github.andreyasadchy.xtra.ui.tv

/**
 * Geometry of the TV side menu reveal.
 *
 * The rail stays on the start edge. Opening grows toward the end edge: right in LTR, left in RTL.
 * Hiding slides the menu off that same start edge.
 */
object TvSideMenuReveal {
    fun visibleWidth(menuWidth: Float, railWidth: Float, open: Float): Float {
        val width = menuWidth.coerceAtLeast(0f)
        val rail = railWidth.coerceIn(0f, width)
        val progress = open.coerceIn(0f, 1f)
        return (rail + (width - rail) * progress).coerceIn(0f, width)
    }

    /** Inclusive start and end of the visible strip, in the menu's local coordinates. */
    fun edges(menuWidth: Float, railWidth: Float, open: Float, rtl: Boolean): Pair<Float, Float> {
        val width = menuWidth.coerceAtLeast(0f)
        val visible = visibleWidth(width, railWidth, open)
        return if (rtl) (width - visible) to width else 0f to visible
    }

    /** Off-screen translation that hides the menu past the start edge. */
    fun hiddenTranslationX(menuWidth: Float, rtl: Boolean): Float {
        val width = menuWidth.coerceAtLeast(0f)
        return if (rtl) width else -width
    }
}

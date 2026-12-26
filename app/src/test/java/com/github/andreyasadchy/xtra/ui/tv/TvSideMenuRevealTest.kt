package com.github.andreyasadchy.xtra.ui.tv

import org.junit.Assert.assertEquals
import org.junit.Test

class TvSideMenuRevealTest {

    @Test
    fun collapsedRailKeepsStartEdgeVisible() {
        assertEquals(68f, TvSideMenuReveal.visibleWidth(menuWidth = 240f, railWidth = 68f, open = 0f), 0.01f)
        assertEquals(0f to 68f, TvSideMenuReveal.edges(240f, 68f, 0f, rtl = false))
        assertEquals(172f to 240f, TvSideMenuReveal.edges(240f, 68f, 0f, rtl = true))
    }

    @Test
    fun openMenuUsesTheFullWidth() {
        assertEquals(240f, TvSideMenuReveal.visibleWidth(240f, 68f, 1f), 0.01f)
        assertEquals(0f to 240f, TvSideMenuReveal.edges(240f, 68f, 1f, rtl = false))
        assertEquals(0f to 240f, TvSideMenuReveal.edges(240f, 68f, 1f, rtl = true))
    }

    @Test
    fun halfOpenGrowsAwayFromTheStartEdge() {
        assertEquals(154f, TvSideMenuReveal.visibleWidth(240f, 68f, 0.5f), 0.01f)
        assertEquals(0f to 154f, TvSideMenuReveal.edges(240f, 68f, 0.5f, rtl = false))
        assertEquals(86f to 240f, TvSideMenuReveal.edges(240f, 68f, 0.5f, rtl = true))
    }

    @Test
    fun hideSlidesOffTheStartEdge() {
        assertEquals(-240f, TvSideMenuReveal.hiddenTranslationX(240f, rtl = false), 0.01f)
        assertEquals(240f, TvSideMenuReveal.hiddenTranslationX(240f, rtl = true), 0.01f)
    }
}

package com.github.andreyasadchy.xtra.ui.tv

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class TvDpadFocusTest {

    @Test
    fun ltrGridLeftEdgeIsFirstColumn() {
        assertTrue(TvDpadFocus.isAtVisualLeftEdge(column = 0, spanCount = 6, isRtl = false))
        assertFalse(TvDpadFocus.isAtVisualLeftEdge(column = 1, spanCount = 6, isRtl = false))
        assertFalse(TvDpadFocus.isAtVisualLeftEdge(column = 5, spanCount = 6, isRtl = false))
    }

    @Test
    fun rtlGridLeftEdgeIsLastColumn() {
        assertFalse(TvDpadFocus.isAtVisualLeftEdge(column = 0, spanCount = 6, isRtl = true))
        assertFalse(TvDpadFocus.isAtVisualLeftEdge(column = 4, spanCount = 6, isRtl = true))
        assertTrue(TvDpadFocus.isAtVisualLeftEdge(column = 5, spanCount = 6, isRtl = true))
    }

    @Test
    fun followingChannelsGridMovesLeftUntilVisualEdgeLtr() {
        // Followed channels: 6 avatars a row. Position 2 is not the left edge.
        assertEquals(1, TvDpadFocus.positionAfterMoveLeft(position = 2, itemCount = 12, spanCount = 6, isRtl = false))
        assertEquals(0, TvDpadFocus.positionAfterMoveLeft(position = 1, itemCount = 12, spanCount = 6, isRtl = false))
        assertNull(TvDpadFocus.positionAfterMoveLeft(position = 0, itemCount = 12, spanCount = 6, isRtl = false))
        assertNull(TvDpadFocus.positionAfterMoveLeft(position = 6, itemCount = 12, spanCount = 6, isRtl = false))
        assertEquals(6, TvDpadFocus.positionAfterMoveLeft(position = 7, itemCount = 12, spanCount = 6, isRtl = false))
    }

    @Test
    fun followingChannelsGridMovesLeftUntilVisualEdgeRtl() {
        // RTL: adapter index 0 is on the right, so Left from 0 goes to 1, and the menu opens at column 5.
        assertEquals(1, TvDpadFocus.positionAfterMoveLeft(position = 0, itemCount = 12, spanCount = 6, isRtl = true))
        assertEquals(2, TvDpadFocus.positionAfterMoveLeft(position = 1, itemCount = 12, spanCount = 6, isRtl = true))
        assertNull(TvDpadFocus.positionAfterMoveLeft(position = 5, itemCount = 12, spanCount = 6, isRtl = true))
        assertEquals(7, TvDpadFocus.positionAfterMoveLeft(position = 6, itemCount = 12, spanCount = 6, isRtl = true))
        assertNull(TvDpadFocus.positionAfterMoveLeft(position = 11, itemCount = 12, spanCount = 6, isRtl = true))
    }

    @Test
    fun liveFollowingGridRightEdgeLtrAndRtl() {
        assertEquals(1, TvDpadFocus.positionAfterMoveRight(position = 0, itemCount = 8, spanCount = 4, isRtl = false))
        assertNull(TvDpadFocus.positionAfterMoveRight(position = 3, itemCount = 8, spanCount = 4, isRtl = false))
        assertEquals(0, TvDpadFocus.positionAfterMoveRight(position = 1, itemCount = 8, spanCount = 4, isRtl = true))
        assertNull(TvDpadFocus.positionAfterMoveRight(position = 0, itemCount = 8, spanCount = 4, isRtl = true))
        assertNull(TvDpadFocus.positionAfterMoveRight(position = 7, itemCount = 8, spanCount = 4, isRtl = false))
    }

    @Test
    fun spanIndexOverridesPositionModuloWhenPresent() {
        assertEquals(2, TvDpadFocus.columnOf(position = 8, spanCount = 6, spanIndex = 2))
        assertEquals(2, TvDpadFocus.columnOf(position = 8, spanCount = 6, spanIndex = -1))
        assertFalse(TvDpadFocus.isAtVisualLeftEdge(TvDpadFocus.columnOf(8, 6, 2), 6, isRtl = false))
    }

    @Test
    fun homeFollowedRowOpensMenuOnlyAtVisualLeftmostCard() {
        assertTrue(TvDpadFocus.shouldOpenMenuOnRowLeft(index = 0, itemCount = 10, isRtl = false))
        assertFalse(TvDpadFocus.shouldOpenMenuOnRowLeft(index = 1, itemCount = 10, isRtl = false))
        assertFalse(TvDpadFocus.shouldOpenMenuOnRowLeft(index = 0, itemCount = 10, isRtl = true))
        assertTrue(TvDpadFocus.shouldOpenMenuOnRowLeft(index = 9, itemCount = 10, isRtl = true))
        assertTrue(TvDpadFocus.shouldOpenMenuOnRowLeft(index = 0, itemCount = 1, isRtl = true))
    }

    @Test
    fun singleColumnAlwaysTreatsLeftAsMenuEdge() {
        assertTrue(TvDpadFocus.isAtVisualLeftEdge(column = 0, spanCount = 1, isRtl = false))
        assertTrue(TvDpadFocus.isAtVisualLeftEdge(column = 0, spanCount = 1, isRtl = true))
        assertNull(TvDpadFocus.positionAfterMoveLeft(position = 3, itemCount = 5, spanCount = 1, isRtl = false))
    }
}

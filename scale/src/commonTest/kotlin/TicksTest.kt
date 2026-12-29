package com.juul.krayon.scale

import kotlinx.datetime.LocalDateTime
import kotlin.test.Test
import kotlin.test.assertEquals

class TicksTest {
    @Test
    fun descendingTicks_keepBothEndpoints() {
        assertEquals(listOf(10.0, 8.0, 6.0, 4.0, 2.0, 0.0), ticks(10.0, 0.0, 5))
        assertEquals(listOf(1f, 0.8f, 0.6f, 0.4f, 0.2f, 0f), ticks(1f, 0f, 5))
    }

    @Test
    fun ticks_supportLargeOffsetsWithSmallSteps() {
        val start = 3_000_000_000.0
        assertEquals(listOf(start, start + 1, start + 2), ticks(start, start + 2, 2))
        assertEquals(listOf(start, start + 0.5, start + 1), ticks(start, start + 1, 2))
    }

    @Test
    fun ticks_supportIncrementsLargerThanInt() {
        assertEquals(listOf(0.0, 5e9, 1e10), ticks(0.0, 1e10, 2))
    }

    @Test
    fun timeTicks_spaceTwoDayIntervalsByDays() {
        fun midnight(day: Int) = LocalDateTime(2026, 1, day, 0, 0)

        assertEquals(listOf(midnight(2), midnight(4), midnight(6)), ticks(midnight(2), midnight(6), 2))
    }

    @Test
    fun timeTicks_keepTwoDaySpacingAcrossMonthBoundaries() {
        val january = listOf(
            LocalDateTime(2026, 1, 30, 0, 0),
            LocalDateTime(2026, 2, 1, 0, 0),
            LocalDateTime(2026, 2, 3, 0, 0),
        )
        val leapYear = listOf(
            LocalDateTime(2024, 2, 28, 0, 0),
            LocalDateTime(2024, 3, 1, 0, 0),
            LocalDateTime(2024, 3, 3, 0, 0),
        )
        for (dates in listOf(january, leapYear)) {
            assertEquals(dates, ticks(dates.first(), dates.last(), 2))
            assertEquals(dates.reversed(), ticks(dates.last(), dates.first(), 2))
        }
    }
}

package com.juul.krayon.scale

import kotlin.test.Test
import kotlin.test.assertEquals

class TicksTest {
    @Test
    fun descendingTicks_keepBothEndpoints() {
        assertEquals(listOf(10.0, 8.0, 6.0, 4.0, 2.0, 0.0), ticks(10.0, 0.0, 5))
        assertEquals(listOf(1f, 0.8f, 0.6f, 0.4f, 0.2f, 0f), ticks(1f, 0f, 5))
    }
}

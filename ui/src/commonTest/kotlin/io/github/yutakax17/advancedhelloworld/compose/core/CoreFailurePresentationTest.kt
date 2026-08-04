package io.github.yutakax17.advancedhelloworld.compose.core

import io.github.yutakax17.advancedhelloworld.core.AppFailure
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class CoreFailurePresentationTest {
    @Test
    fun mapsRetryableCoreFailureIntoUiPresentation() {
        val presentation =
            AppFailure.Connectivity("Offline").toCoreFailurePresentation()

        assertEquals("Offline", presentation.message)
        assertTrue(presentation.retryable)
    }

    @Test
    fun preservesNonRetryableCoreFailurePolicy() {
        val presentation =
            AppFailure.InvalidData("Invalid message").toCoreFailurePresentation()

        assertEquals("Invalid message", presentation.message)
        assertFalse(presentation.retryable)
    }
}

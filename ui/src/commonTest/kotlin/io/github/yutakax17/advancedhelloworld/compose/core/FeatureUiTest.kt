package io.github.yutakax17.advancedhelloworld.compose.core

import kotlin.test.Test
import kotlin.test.assertFailsWith

class FeatureUiTest {
    @Test
    fun rejectsRelativeRoute() {
        assertFailsWith<IllegalArgumentException> {
            FeatureDestination(route = "messages", title = "Messages", content = {})
        }
    }

    @Test
    fun rejectsDuplicateRoutes() {
        val destination = FeatureDestination(route = "/", title = "Messages", content = {})

        assertFailsWith<IllegalArgumentException> {
            FeatureUi(id = "messages", destinations = listOf(destination, destination))
        }
    }
}

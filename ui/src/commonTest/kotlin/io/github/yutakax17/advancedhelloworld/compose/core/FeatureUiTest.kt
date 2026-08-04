package io.github.yutakax17.advancedhelloworld.compose.core

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class FeatureUiTest {
    @Test
    fun usesIndependentFeatureUiContractVersion() {
        val feature =
            FeatureUi(
                id = "messages",
                destinations =
                listOf(
                    FeatureDestination(route = "/messages", title = "Messages", content = {}),
                ),
            )

        assertEquals(FEATURE_UI_CONTRACT_VERSION, feature.contractVersion)
    }

    @Test
    fun factoryReceivesDependenciesAndCreatesFeature() {
        val factory =
            FeatureUiFactory<String> { dependency ->
                FeatureUi(
                    id = dependency,
                    destinations =
                    listOf(
                        FeatureDestination(route = "/messages", title = "Messages", content = {}),
                    ),
                )
            }

        assertEquals("messages", factory.create("messages").id)
    }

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

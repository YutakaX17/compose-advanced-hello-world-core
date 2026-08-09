package io.github.yutakax17.advancedhelloworld.compose.core

import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.assertHasClickAction
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.v2.runComposeUiTest
import kotlin.test.Test
import kotlin.test.assertTrue

@OptIn(ExperimentalTestApi::class)
class StateComponentsTest {
    @Test
    fun loadingAndGeneratedResourcesRender() = runComposeUiTest {
        setContent {
            AdvancedHelloWorldTheme {
                LoadingState()
            }
        }

        onNodeWithText("Loading").assertIsDisplayed()
    }

    @Test
    fun emptyStateRendersAccessibleCopy() = runComposeUiTest {
        setContent {
            AdvancedHelloWorldTheme {
                EmptyState()
            }
        }

        onNodeWithText("Nothing here yet").assertIsDisplayed()
        onNodeWithText("Content will appear here when it is available.").assertIsDisplayed()
    }

    @Test
    fun retryActionIsClickableAndInvokesCallback() = runComposeUiTest {
        var retried = false
        setContent {
            AdvancedHelloWorldTheme {
                ErrorState(
                    message = "Unable to load",
                    onRetry = { retried = true },
                )
            }
        }

        onNodeWithText("Unable to load").assertIsDisplayed()
        onNodeWithText("Retry")
            .assertHasClickAction()
            .performClick()
        assertTrue(retried)
    }

    @Test
    fun appShellRendersTitleAndFeatureContent() = runComposeUiTest {
        setContent {
            AppShell(title = "Messages") {
                PendingState(message = "Posting")
            }
        }

        onNodeWithText("Messages").assertIsDisplayed()
        onNodeWithText("Posting").assertIsDisplayed()
    }
}

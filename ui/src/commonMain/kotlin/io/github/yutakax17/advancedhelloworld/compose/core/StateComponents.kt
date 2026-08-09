package io.github.yutakax17.advancedhelloworld.compose.core

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.sizeIn
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import io.github.yutakax17.advancedhelloworld.compose.core.resources.Res
import io.github.yutakax17.advancedhelloworld.compose.core.resources.empty_state_body
import io.github.yutakax17.advancedhelloworld.compose.core.resources.empty_state_title
import io.github.yutakax17.advancedhelloworld.compose.core.resources.loading
import io.github.yutakax17.advancedhelloworld.compose.core.resources.pending
import io.github.yutakax17.advancedhelloworld.compose.core.resources.retry
import org.jetbrains.compose.resources.stringResource

@Composable
public fun LoadingState(
    modifier: Modifier = Modifier,
    message: String = stringResource(Res.string.loading),
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(AdvancedHelloWorldSpacing.Medium)
            .semantics {
                liveRegion = LiveRegionMode.Polite
            },
        horizontalArrangement = Arrangement.spacedBy(AdvancedHelloWorldSpacing.Small),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        CircularProgressIndicator()
        Text(message)
    }
}

@Composable
public fun EmptyState(
    modifier: Modifier = Modifier,
    title: String = stringResource(Res.string.empty_state_title),
    message: String = stringResource(Res.string.empty_state_body),
) {
    MessageState(
        modifier = modifier,
        title = title,
        message = message,
    )
}

@Composable
public fun ErrorState(
    message: String,
    onRetry: () -> Unit,
    modifier: Modifier = Modifier,
) {
    MessageState(
        modifier = modifier.semantics {
            liveRegion = LiveRegionMode.Assertive
        },
        title = "Error",
        message = message,
        action = {
            RetryAction(onRetry = onRetry)
        },
    )
}

@Composable
public fun PendingState(
    modifier: Modifier = Modifier,
    message: String = stringResource(Res.string.pending),
) {
    MessageState(
        modifier = modifier.semantics {
            liveRegion = LiveRegionMode.Polite
        },
        title = message,
        message = "",
    )
}

@Composable
public fun RetryAction(
    onRetry: () -> Unit,
    modifier: Modifier = Modifier,
    label: String = stringResource(Res.string.retry),
) {
    Button(
        modifier = modifier
            .sizeIn(
                minWidth = AdvancedHelloWorldSpacing.MinimumTouchTarget,
                minHeight = AdvancedHelloWorldSpacing.MinimumTouchTarget,
            )
            .semantics {
                role = Role.Button
            },
        onClick = onRetry,
    ) {
        Text(label)
    }
}

@Composable
private fun MessageState(
    title: String,
    message: String,
    modifier: Modifier = Modifier,
    action: (@Composable () -> Unit)? = null,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(AdvancedHelloWorldSpacing.Medium),
        verticalArrangement = Arrangement.spacedBy(AdvancedHelloWorldSpacing.Small),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.semantics {
                heading()
            },
        )
        if (message.isNotEmpty()) {
            Text(
                text = message,
                style = MaterialTheme.typography.bodyMedium,
            )
        }
        action?.invoke()
    }
}

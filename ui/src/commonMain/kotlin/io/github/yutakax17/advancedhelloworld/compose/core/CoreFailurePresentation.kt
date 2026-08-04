package io.github.yutakax17.advancedhelloworld.compose.core

import io.github.yutakax17.advancedhelloworld.core.AppFailure
import io.github.yutakax17.advancedhelloworld.core.RetryDirective

public data class CoreFailurePresentation(
    public val message: String,
    public val retryable: Boolean,
)

public fun AppFailure.toCoreFailurePresentation(): CoreFailurePresentation = CoreFailurePresentation(
    message = message,
    retryable = retryDirective == RetryDirective.RETRY,
)

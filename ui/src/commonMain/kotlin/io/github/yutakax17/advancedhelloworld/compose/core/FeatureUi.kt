package io.github.yutakax17.advancedhelloworld.compose.core

import androidx.compose.runtime.Composable

public const val FEATURE_UI_CONTRACT_VERSION: Int = 1

public data class FeatureDestination(
    public val route: String,
    public val title: String,
    public val content: @Composable () -> Unit,
) {
    init {
        require(route.startsWith("/")) { "feature route must start with '/'" }
        require(title.isNotBlank()) { "feature title must not be blank" }
    }
}

public data class FeatureUi(
    public val id: String,
    public val destinations: List<FeatureDestination>,
    public val contractVersion: Int = FEATURE_UI_CONTRACT_VERSION,
) {
    init {
        require(id.matches(Regex("^[a-z][a-z0-9-]*$"))) {
            "feature id must use lower-case letters, digits, and hyphens"
        }
        require(contractVersion == FEATURE_UI_CONTRACT_VERSION) {
            "unsupported feature UI contract: $contractVersion"
        }
        require(destinations.map(FeatureDestination::route).distinct().size == destinations.size) {
            "feature destination routes must be unique"
        }
    }
}

public fun interface FeatureUiFactory<in Dependencies> {
    public fun create(dependencies: Dependencies): FeatureUi
}

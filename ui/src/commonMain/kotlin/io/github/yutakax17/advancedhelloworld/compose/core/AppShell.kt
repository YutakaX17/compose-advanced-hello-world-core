package io.github.yutakax17.advancedhelloworld.compose.core

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics

@Composable
@OptIn(ExperimentalMaterial3Api::class)
public fun AppShell(
    title: String = "Advanced Hello World",
    content: @Composable () -> Unit,
) {
    AdvancedHelloWorldTheme {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text(title) },
                    modifier = Modifier.semantics {
                        heading()
                    },
                )
            },
        ) { padding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
            ) {
                content()
            }
        }
    }
}

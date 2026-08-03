package io.github.yutakax17.advancedhelloworld.compose.core

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
public fun AdvancedHelloWorldTheme(content: @Composable () -> Unit): Unit {
    MaterialTheme(content = content)
}

@Composable
@OptIn(ExperimentalMaterial3Api::class)
public fun AppShell(
    title: String = "Advanced Hello World",
    content: @Composable () -> Unit,
): Unit {
    AdvancedHelloWorldTheme {
        Scaffold(
            topBar = {
                TopAppBar(title = { Text(title) })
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

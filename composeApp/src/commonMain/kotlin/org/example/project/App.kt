package org.example.project

import androidx.compose.runtime.Composable
import org.example.project.feature.coins.presentation.CoinsListScreen
import org.example.project.theme.AppTheme
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
@Preview
fun App() {
    AppTheme {
        CoinsListScreen { }
    }
}
package com.example.budgetapp.presentation.ui

import androidx.compose.animation.Crossfade
import androidx.compose.animation.core.tween
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.layout.fillMaxSize
import com.example.budgetapp.presentation.ui.theme.Canvas
import com.example.budgetapp.presentation.ui.theme.Purple
import com.example.budgetapp.presentation.viewmodel.BudgetViewModel
import kotlinx.coroutines.delay

@Composable
fun BudgetApp(viewModel: BudgetViewModel) {
    var showSplash by remember { mutableStateOf(true) }
    LaunchedEffect(Unit) {
        delay(1_200)
        showSplash = false
    }
    MaterialTheme(colorScheme = lightColorScheme(primary = Purple, background = Canvas, surface = Color.White)) {
        Surface(Modifier.fillMaxSize(), color = Canvas) {
            Crossfade(targetState = showSplash, animationSpec = tween(350), label = "screen") { splash ->
                if (splash) SplashScreen() else HomeScreen(viewModel)
            }
        }
    }
}

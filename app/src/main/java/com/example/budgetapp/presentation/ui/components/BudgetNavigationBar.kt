package com.example.budgetapp.presentation.ui.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.PieChart
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector

private data class NavigationItem(val title: String, val icon: ImageVector)

@Composable
fun BudgetNavigationBar(selectedIndex: Int, onSelected: (Int) -> Unit) {
    val items = listOf(
        NavigationItem("Home", Icons.Default.Home),
        NavigationItem("Insights", Icons.Default.PieChart),
        NavigationItem("Profile", Icons.Default.Person),
    )
    NavigationBar {
        items.forEachIndexed { index, item ->
            NavigationBarItem(
                selected = selectedIndex == index,
                onClick = { onSelected(index) },
                icon = { Icon(item.icon, contentDescription = item.title) },
                label = { Text(item.title) },
            )
        }
    }
}

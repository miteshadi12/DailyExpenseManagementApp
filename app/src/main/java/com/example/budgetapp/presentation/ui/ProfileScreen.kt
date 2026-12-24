package com.example.budgetapp.presentation.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.budgetapp.domain.model.MonthlyBudgetSummary
import com.example.budgetapp.presentation.ui.components.MonthlyBudgetCard
import com.example.budgetapp.presentation.ui.theme.Ink
import com.example.budgetapp.presentation.ui.theme.Muted

@Composable
fun ProfileScreen(monthlyBudgets: List<MonthlyBudgetSummary>, modifier: Modifier = Modifier) {
    Column(modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = 20.dp)) {
        Spacer(Modifier.height(20.dp))
        Text("Profile", color = Ink, fontSize = 25.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(4.dp))
        Text("Your monthly budget and savings progress", color = Muted, fontSize = 13.sp)
        Spacer(Modifier.height(22.dp))
        Text("Last 12 months", color = Ink, fontSize = 19.sp, fontWeight = FontWeight.Bold)
        Text("Savings goal is 20% of each month’s income", color = Muted, fontSize = 12.sp)
        Spacer(Modifier.height(14.dp))
        monthlyBudgets.forEach { month ->
            MonthlyBudgetCard(month)
            Spacer(Modifier.height(10.dp))
        }
        Spacer(Modifier.height(16.dp))
    }
}

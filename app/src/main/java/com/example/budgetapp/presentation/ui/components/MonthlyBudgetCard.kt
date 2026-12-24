package com.example.budgetapp.presentation.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.budgetapp.domain.model.MonthlyBudgetSummary
import com.example.budgetapp.presentation.ui.theme.Ink
import com.example.budgetapp.presentation.ui.theme.Muted
import com.example.budgetapp.presentation.ui.util.formatRupees
import java.time.format.DateTimeFormatter
import java.util.Locale

@Composable
fun MonthlyBudgetCard(month: MonthlyBudgetSummary) {
    val statusColor = when {
        month.metSavingsTarget -> Color(0xFF08735B)
        month.hasBudgetData -> Color(0xFFB45A0A)
        else -> Muted
    }
    val backgroundColor = when {
        month.metSavingsTarget -> Color(0xFFE9F7F1)
        month.hasBudgetData -> Color(0xFFFFF3E6)
        else -> Color.White
    }
    val statusText = when {
        month.metSavingsTarget -> "Savings target met"
        month.hasBudgetData -> "Savings target not met"
        else -> "No budget activity recorded"
    }
    val progress = if (month.savingsTarget > 0.0) {
        (month.savings / month.savingsTarget).toFloat().coerceIn(0f, 1f)
    } else 0f

    Surface(color = backgroundColor, shape = RoundedCornerShape(20.dp)) {
        Column(Modifier.fillMaxWidth().padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    month.month.format(DateTimeFormatter.ofPattern("MMMM yyyy", Locale.getDefault())),
                    color = Ink,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.weight(1f),
                )
                Text(statusText, color = statusColor, fontSize = 11.sp, fontWeight = FontWeight.SemiBold)
            }
            Spacer(Modifier.height(10.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("Saved ${formatRupees(month.savings)}", color = Ink, fontSize = 13.sp, fontWeight = FontWeight.SemiBold, modifier = Modifier.weight(1f))
                Text("Goal ${formatRupees(month.savingsTarget)}", color = Muted, fontSize = 12.sp)
            }
            Spacer(Modifier.height(7.dp))
            LinearProgressIndicator(
                progress = { progress },
                modifier = Modifier.fillMaxWidth().height(5.dp),
                color = statusColor,
                trackColor = Color.White.copy(alpha = .8f),
            )
            Spacer(Modifier.height(10.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(18.dp)) {
                Text("Income  ${formatRupees(month.income)}", color = Muted, fontSize = 11.sp)
                Text("Expenses  ${formatRupees(month.expenses)}", color = Muted, fontSize = 11.sp)
            }
            if (month.hasBudgetData) {
                Spacer(Modifier.height(7.dp))
                Text(
                    if (month.metSavingsTarget) "Great work, you reached your savings goal." else "Save ${formatRupees((month.savingsTarget - month.savings).coerceAtLeast(0.0))} more to reach your goal.",
                    color = statusColor,
                    fontSize = 11.sp,
                )
            }
        }
    }
}

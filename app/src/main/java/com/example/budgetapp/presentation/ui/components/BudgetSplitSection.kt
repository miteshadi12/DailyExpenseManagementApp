package com.example.budgetapp.presentation.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.budgetapp.domain.model.BudgetAllocation
import com.example.budgetapp.domain.model.BudgetBucket
import com.example.budgetapp.presentation.ui.theme.Ink
import com.example.budgetapp.presentation.ui.theme.Muted
import com.example.budgetapp.presentation.ui.util.formatRupees

private fun BudgetBucket.accent(): Color = when (this) {
    BudgetBucket.NEEDS -> Color(0xFF08735B)
    BudgetBucket.WANTS -> Color(0xFFB45A0A)
    BudgetBucket.SAVINGS -> Color(0xFF9B5148)
}

@Composable
fun BudgetSplitSection(allocations: List<BudgetAllocation>) {
    Column {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("Your 50/30/20 split", color = Ink, fontSize = 18.sp, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
            Text("Monthly plan", color = Muted, fontSize = 11.sp)
        }
        Spacer(Modifier.height(5.dp))
        Text("Each section is based on your monthly income", color = Muted, fontSize = 12.sp)
        Spacer(Modifier.height(12.dp))
        allocations.forEach { allocation ->
            Column(
                Modifier.fillMaxWidth().padding(bottom = 10.dp).clip(RoundedCornerShape(20.dp))
                    .background(Color.White).padding(horizontal = 16.dp, vertical = 14.dp),
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("${allocation.bucket.label} (${allocation.bucket.percent}%)", color = Ink, fontSize = 15.sp, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
                    Text("${formatRupees(allocation.remaining)} left", color = allocation.bucket.accent(), fontSize = 14.sp, fontWeight = FontWeight.Bold)
                }
                Spacer(Modifier.height(8.dp))
                LinearProgressIndicator(
                    progress = { allocation.progress },
                    modifier = Modifier.fillMaxWidth().height(6.dp).clip(CircleShape),
                    color = allocation.bucket.accent(),
                    trackColor = Color(0xFFE9ECEB),
                )
                Spacer(Modifier.height(7.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("${formatRupees(allocation.spent)} of ${formatRupees(allocation.allocated)}", color = Muted, fontSize = 12.sp, modifier = Modifier.weight(1f))
                    Text(allocation.bucket.hint, color = Muted, fontSize = 11.sp)
                }
            }
        }
    }
}

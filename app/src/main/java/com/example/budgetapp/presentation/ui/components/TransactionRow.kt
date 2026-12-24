package com.example.budgetapp.presentation.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.budgetapp.presentation.ui.theme.Ink
import com.example.budgetapp.presentation.ui.theme.IncomeGreen
import com.example.budgetapp.presentation.ui.theme.Muted
import com.example.budgetapp.presentation.ui.util.formatRupees

@Composable
fun TransactionRow(
    title: String,
    note: String,
    amount: Double,
    emoji: String,
    isIncome: Boolean,
    onDelete: () -> Unit,
) {
    Row(Modifier.fillMaxWidth().padding(vertical = 9.dp), verticalAlignment = Alignment.CenterVertically) {
        val tint = if (isIncome) Color(0xFFE7F7F0) else Color(0xFFFFF1E5)
        Box(Modifier.size(44.dp).clip(RoundedCornerShape(15.dp)).background(tint), contentAlignment = Alignment.Center) {
            Text(emoji, fontSize = 19.sp)
        }
        Spacer(Modifier.width(12.dp))
        Column(Modifier.weight(1f)) {
            Text(title, color = Ink, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
            Text(note, color = Muted, fontSize = 11.sp)
        }
        Text(
            (if (isIncome) "+" else "−") + formatRupees(amount),
            color = if (isIncome) IncomeGreen else Ink,
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold,
        )
        IconButton(onClick = onDelete, modifier = Modifier.size(36.dp)) {
            Icon(Icons.Default.DeleteOutline, contentDescription = "Delete $title", tint = Muted, modifier = Modifier.size(19.dp))
        }
    }
}

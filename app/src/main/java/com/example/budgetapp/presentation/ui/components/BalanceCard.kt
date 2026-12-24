package com.example.budgetapp.presentation.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalanceWallet
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.budgetapp.presentation.ui.util.formatRupees

@Composable
fun BalanceCard(balance: Double) {
    Column(
        Modifier.fillMaxWidth().clip(RoundedCornerShape(24.dp))
            .background(Brush.linearGradient(listOf(Color(0xFF5144D8), Color(0xFF8172F2))))
            .padding(20.dp),
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("TOTAL BALANCE", color = Color.White.copy(alpha = .78f), fontSize = 11.sp, fontWeight = FontWeight.SemiBold, modifier = Modifier.weight(1f))
            Icon(Icons.Default.AccountBalanceWallet, null, tint = Color.White.copy(alpha = .86f), modifier = Modifier.size(20.dp))
        }
        Spacer(Modifier.height(7.dp))
        Text(formatRupees(balance), color = Color.White, fontSize = 34.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(16.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("INR", color = Color(0xFFD7FFE9), fontSize = 12.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.width(7.dp))
            Text("Indian rupees", color = Color.White.copy(alpha = .75f), fontSize = 12.sp)
        }
    }
}

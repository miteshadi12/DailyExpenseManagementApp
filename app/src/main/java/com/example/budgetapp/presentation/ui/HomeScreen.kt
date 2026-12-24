package com.example.budgetapp.presentation.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowDownward
import androidx.compose.material.icons.filled.ArrowUpward
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.budgetapp.domain.model.BudgetOverview
import com.example.budgetapp.domain.model.EntryType
import com.example.budgetapp.domain.model.MoneyEntry
import com.example.budgetapp.presentation.ui.components.AddEntryDialog
import com.example.budgetapp.presentation.ui.components.BalanceCard
import com.example.budgetapp.presentation.ui.components.BudgetNavigationBar
import com.example.budgetapp.presentation.ui.components.BudgetSplitSection
import com.example.budgetapp.presentation.ui.components.DeleteEntryDialog
import com.example.budgetapp.presentation.ui.components.SummaryCard
import com.example.budgetapp.presentation.ui.components.TransactionRow
import com.example.budgetapp.presentation.ui.theme.Canvas
import com.example.budgetapp.presentation.ui.theme.Ink
import com.example.budgetapp.presentation.ui.theme.Muted
import com.example.budgetapp.presentation.ui.theme.Purple
import com.example.budgetapp.presentation.ui.util.formatRupees
import com.example.budgetapp.presentation.viewmodel.BudgetViewModel
import java.time.YearMonth
import java.time.format.DateTimeFormatter
import java.util.Locale

@Composable
fun HomeScreen(viewModel: BudgetViewModel) {
    val overview by viewModel.overview.collectAsStateWithLifecycle()
    var selectedTab by remember { mutableIntStateOf(0) }
    var showAddDialog by remember { mutableStateOf(false) }
    var addType by remember { mutableStateOf(EntryType.EXPENSE) }
    var pendingDeleteId by remember { mutableStateOf<String?>(null) }
    val pendingDelete = overview.entries.firstOrNull { it.id == pendingDeleteId }

    Scaffold(
        containerColor = Canvas,
        floatingActionButton = {
            if (selectedTab != 2) {
                FloatingActionButton(
                    onClick = { addType = EntryType.EXPENSE; showAddDialog = true },
                    containerColor = Purple,
                    contentColor = Color.White,
                    shape = CircleShape,
                ) {
                    Icon(Icons.Default.Add, contentDescription = "Add income or expense")
                }
            }
        },
        bottomBar = { BudgetNavigationBar(selectedTab, onSelected = { selectedTab = it }) },
    ) { padding ->
        if (selectedTab == 2) {
            ProfileScreen(overview.monthlyBudgets, Modifier.padding(padding))
        } else {
            HomeDashboardContent(
                overview = overview,
                padding = padding,
                onSeeAll = { selectedTab = 1 },
                onDelete = { pendingDeleteId = it.id },
            )
        }
    }

    if (showAddDialog) {
        AddEntryDialog(
            initialType = addType,
            onDismiss = { showAddDialog = false },
            onSave = { type, title, amount, bucket ->
                viewModel.addEntry(type, title, amount, bucket)
                showAddDialog = false
            },
        )
    }

    pendingDelete?.let { entry ->
        DeleteEntryDialog(
            entry = entry,
            onDismiss = { pendingDeleteId = null },
            onConfirm = {
                viewModel.deleteEntry(entry.id)
                pendingDeleteId = null
            },
        )
    }
}

@Composable
private fun HomeDashboardContent(
    overview: BudgetOverview,
    padding: PaddingValues,
    onSeeAll: () -> Unit,
    onDelete: (MoneyEntry) -> Unit,
) {
    Column(Modifier.fillMaxSize().padding(padding).verticalScroll(rememberScrollState()).padding(horizontal = 20.dp)) {
        Spacer(Modifier.height(16.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text("YOUR BUDGET", color = Muted, fontSize = 11.sp, fontWeight = FontWeight.SemiBold, letterSpacing = 1.2.sp)
                Text("Good morning, Alex", color = Ink, fontSize = 23.sp, fontWeight = FontWeight.Bold)
            }
            Box(Modifier.size(44.dp).clip(CircleShape).background(Color(0xFFE9E7FF)), contentAlignment = Alignment.Center) {
                Text("A", color = Purple, fontWeight = FontWeight.Bold, fontSize = 18.sp)
            }
        }
        Spacer(Modifier.height(22.dp))
        BalanceCard(overview.balance)
        Spacer(Modifier.height(20.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("This month", color = Ink, fontSize = 18.sp, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
            Text(YearMonth.now().format(DateTimeFormatter.ofPattern("MMMM yyyy", Locale.getDefault())), color = Muted, fontSize = 12.sp)
        }
        Spacer(Modifier.height(12.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            SummaryCard("Income", formatRupees(overview.income), Icons.Default.ArrowDownward, Color(0xFF24A77A), Modifier.weight(1f))
            SummaryCard("Expenses", formatRupees(overview.expenses), Icons.Default.ArrowUpward, Color(0xFFEF7B68), Modifier.weight(1f))
        }
        Spacer(Modifier.height(22.dp))
        BudgetSplitSection(overview.allocations)
        Spacer(Modifier.height(22.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("Recent transactions", color = Ink, fontSize = 18.sp, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
            TextButton(onClick = onSeeAll, contentPadding = PaddingValues(0.dp)) { Text("See all", color = Purple, fontSize = 13.sp) }
        }
        Spacer(Modifier.height(2.dp))
        if (overview.entries.isEmpty()) {
            Text("No transactions yet. Tap + to add one.", color = Muted, fontSize = 13.sp, modifier = Modifier.padding(vertical = 18.dp))
        } else {
            overview.entries.take(5).forEach { entry ->
                TransactionRow(
                    title = entry.title,
                    note = entry.note,
                    amount = entry.amount,
                    emoji = entryEmoji(entry.title, entry.type),
                    isIncome = entry.type == EntryType.INCOME,
                    onDelete = { onDelete(entry) },
                )
            }
        }
        Spacer(Modifier.height(16.dp))
    }
}

private fun entryEmoji(title: String, type: EntryType): String {
    if (type == EntryType.INCOME) return "💰"
    return when {
        title.contains("grocery", ignoreCase = true) -> "🛒"
        title.contains("rent", ignoreCase = true) || title.contains("home", ignoreCase = true) -> "🏠"
        title.contains("coffee", ignoreCase = true) || title.contains("dining", ignoreCase = true) -> "☕"
        title.contains("transport", ignoreCase = true) -> "🚌"
        else -> "🧾"
    }
}

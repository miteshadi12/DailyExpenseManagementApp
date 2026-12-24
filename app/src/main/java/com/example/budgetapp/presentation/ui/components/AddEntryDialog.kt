package com.example.budgetapp.presentation.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.FilterChip
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.budgetapp.domain.model.BudgetBucket
import com.example.budgetapp.domain.model.EntryType
import com.example.budgetapp.presentation.ui.theme.Muted

@Composable
fun AddEntryDialog(
    initialType: EntryType,
    onDismiss: () -> Unit,
    onSave: (EntryType, String, Double, BudgetBucket) -> Unit,
) {
    var type by remember(initialType) { mutableStateOf(initialType) }
    var bucket by remember { mutableStateOf(BudgetBucket.NEEDS) }
    var title by remember { mutableStateOf("") }
    var amountText by remember { mutableStateOf("") }
    val amount = amountText.toDoubleOrNull()
    val canSave = title.isNotBlank() && amount != null && amount > 0.0

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(if (type == EntryType.INCOME) "Add income source" else "Add expense") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    FilterChip(selected = type == EntryType.INCOME, onClick = { type = EntryType.INCOME }, label = { Text("Income") })
                    FilterChip(selected = type == EntryType.EXPENSE, onClick = { type = EntryType.EXPENSE }, label = { Text("Expense") })
                }
                if (type == EntryType.EXPENSE) {
                    Text("Budget section", color = Muted, fontSize = 12.sp)
                    Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                        BudgetBucket.values().forEach { option ->
                            FilterChip(selected = bucket == option, onClick = { bucket = option }, label = { Text(option.label) })
                        }
                    }
                }
                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text(if (type == EntryType.INCOME) "Income source" else "Expense name") },
                    placeholder = { Text(if (type == EntryType.INCOME) "e.g. Salary" else "e.g. Groceries") },
                    singleLine = true,
                )
                OutlinedTextField(
                    value = amountText,
                    onValueChange = { amountText = it.filter { char -> char.isDigit() || char == '.' } },
                    label = { Text("Amount (₹)") },
                    leadingIcon = { Text("₹", color = Muted) },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    singleLine = true,
                )
            }
        },
        confirmButton = {
            TextButton(enabled = canSave, onClick = { onSave(type, title.trim(), amount!!, bucket) }) { Text("Save") }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Cancel") } },
    )
}

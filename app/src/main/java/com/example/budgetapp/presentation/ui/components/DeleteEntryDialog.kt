package com.example.budgetapp.presentation.ui.components

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import com.example.budgetapp.domain.model.MoneyEntry
import com.example.budgetapp.presentation.ui.util.formatRupees

@Composable
fun DeleteEntryDialog(
    entry: MoneyEntry,
    onDismiss: () -> Unit,
    onConfirm: () -> Unit,
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Delete transaction?") },
        text = { Text("Delete “${entry.title}” for ${formatRupees(entry.amount)}? This cannot be undone.") },
        confirmButton = { TextButton(onClick = onConfirm) { Text("Delete", color = Color(0xFFB3261E)) } },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Cancel") } },
    )
}

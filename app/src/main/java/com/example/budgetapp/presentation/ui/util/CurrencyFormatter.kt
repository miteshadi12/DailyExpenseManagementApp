package com.example.budgetapp.presentation.ui.util

import java.text.NumberFormat
import java.util.Locale

fun formatRupees(amount: Double): String {
    val formatter = NumberFormat.getNumberInstance(Locale("en", "IN")).apply {
        maximumFractionDigits = 0
        minimumFractionDigits = 0
    }
    return "₹${formatter.format(amount)}"
}

package com.example.budgetapp.domain.model

import java.time.LocalDate
import java.time.YearMonth

enum class EntryType { INCOME, EXPENSE }

enum class BudgetBucket(val label: String, val percent: Int, val hint: String) {
    NEEDS("Needs", 50, "Housing, bills & essentials"),
    WANTS("Wants", 30, "Dining, fun & extras"),
    SAVINGS("Savings", 20, "Reserves & investments"),
}

data class MoneyEntry(
    val id: String,
    val title: String,
    val amount: Double,
    val type: EntryType,
    val note: String,
    val bucket: BudgetBucket? = null,
    val occurredAt: LocalDate = LocalDate.now(),
)

data class BudgetLedger(
    val openingBalance: Double,
    val entries: List<MoneyEntry>,
)

data class BudgetAllocation(
    val bucket: BudgetBucket,
    val allocated: Double,
    val spent: Double,
) {
    val remaining: Double get() = (allocated - spent).coerceAtLeast(0.0)
    val progress: Float get() = if (allocated > 0.0) (spent / allocated).toFloat().coerceIn(0f, 1f) else 0f
}

data class MonthlyBudgetSummary(
    val month: YearMonth,
    val income: Double,
    val expenses: Double,
    val savings: Double,
    val savingsTarget: Double,
    val hasBudgetData: Boolean,
) {
    val metSavingsTarget: Boolean get() = hasBudgetData && income > 0.0 && savings >= savingsTarget
}

data class BudgetOverview(
    val entries: List<MoneyEntry>,
    val balance: Double,
    val income: Double,
    val expenses: Double,
    val allocations: List<BudgetAllocation>,
    val monthlyBudgets: List<MonthlyBudgetSummary>,
) {
    companion object {
        val Empty = BudgetOverview(emptyList(), 0.0, 0.0, 0.0, emptyList(), emptyList())
    }
}

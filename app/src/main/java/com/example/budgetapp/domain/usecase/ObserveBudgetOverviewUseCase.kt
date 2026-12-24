package com.example.budgetapp.domain.usecase

import com.example.budgetapp.domain.model.BudgetAllocation
import com.example.budgetapp.domain.model.BudgetBucket
import com.example.budgetapp.domain.model.BudgetOverview
import com.example.budgetapp.domain.model.EntryType
import com.example.budgetapp.domain.model.MonthlyBudgetSummary
import com.example.budgetapp.domain.repository.BudgetRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.time.YearMonth

class ObserveBudgetOverviewUseCase(private val repository: BudgetRepository) {
    operator fun invoke(): Flow<BudgetOverview> = repository.observeLedger().map { ledger ->
        val currentMonth = YearMonth.now()
        val currentEntries = ledger.entries.filter { YearMonth.from(it.occurredAt) == currentMonth }
        val income = currentEntries.filter { it.type == EntryType.INCOME }.sumOf { it.amount }
        val expenses = currentEntries
            .filter { it.type == EntryType.EXPENSE && it.bucket != BudgetBucket.SAVINGS }
            .sumOf { it.amount }
        val totalIncome = ledger.entries.filter { it.type == EntryType.INCOME }.sumOf { it.amount }
        val totalOutflow = ledger.entries.filter { it.type == EntryType.EXPENSE }.sumOf { it.amount }
        val allocations = BudgetBucket.values().map { bucket ->
            val spent = currentEntries
                .filter { it.type == EntryType.EXPENSE && it.bucket == bucket }
                .sumOf { it.amount }
            BudgetAllocation(bucket, income * bucket.percent / 100.0, spent)
        }
        val monthlyBudgets = (0L..11L).map { monthsBack ->
            val month = currentMonth.minusMonths(monthsBack)
            val monthEntries = ledger.entries.filter { YearMonth.from(it.occurredAt) == month }
            val monthIncome = monthEntries.filter { it.type == EntryType.INCOME }.sumOf { it.amount }
            val monthExpenses = monthEntries
                .filter { it.type == EntryType.EXPENSE && it.bucket != BudgetBucket.SAVINGS }
                .sumOf { it.amount }
            val monthSavings = monthEntries
                .filter { it.type == EntryType.EXPENSE && it.bucket == BudgetBucket.SAVINGS }
                .sumOf { it.amount }
            MonthlyBudgetSummary(
                month = month,
                income = monthIncome,
                expenses = monthExpenses,
                savings = monthSavings,
                savingsTarget = monthIncome * BudgetBucket.SAVINGS.percent / 100.0,
                hasBudgetData = monthEntries.isNotEmpty(),
            )
        }
        BudgetOverview(
            entries = ledger.entries,
            balance = ledger.openingBalance + totalIncome - totalOutflow,
            income = income,
            expenses = expenses,
            allocations = allocations,
            monthlyBudgets = monthlyBudgets,
        )
    }
}

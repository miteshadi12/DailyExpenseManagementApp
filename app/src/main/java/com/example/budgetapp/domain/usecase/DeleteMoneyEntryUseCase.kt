package com.example.budgetapp.domain.usecase

import com.example.budgetapp.domain.repository.BudgetRepository

class DeleteMoneyEntryUseCase(private val repository: BudgetRepository) {
    suspend operator fun invoke(id: String) {
        repository.deleteEntry(id)
    }
}

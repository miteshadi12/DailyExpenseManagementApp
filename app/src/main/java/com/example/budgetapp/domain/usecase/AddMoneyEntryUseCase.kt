package com.example.budgetapp.domain.usecase

import com.example.budgetapp.domain.model.BudgetBucket
import com.example.budgetapp.domain.model.EntryType
import com.example.budgetapp.domain.repository.BudgetRepository

class AddMoneyEntryUseCase(private val repository: BudgetRepository) {
    suspend operator fun invoke(type: EntryType, title: String, amount: Double, bucket: BudgetBucket) {
        repository.addEntry(type, title, amount, bucket)
    }
}

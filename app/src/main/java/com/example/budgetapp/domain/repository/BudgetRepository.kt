package com.example.budgetapp.domain.repository

import com.example.budgetapp.domain.model.BudgetLedger
import com.example.budgetapp.domain.model.BudgetBucket
import com.example.budgetapp.domain.model.EntryType
import kotlinx.coroutines.flow.Flow

interface BudgetRepository {
    fun observeLedger(): Flow<BudgetLedger>
    suspend fun addEntry(type: EntryType, title: String, amount: Double, bucket: BudgetBucket)
    suspend fun deleteEntry(id: String)
}

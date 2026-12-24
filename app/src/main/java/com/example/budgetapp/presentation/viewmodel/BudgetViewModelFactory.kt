package com.example.budgetapp.presentation.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.budgetapp.data.repository.LocalBudgetRepository
import com.example.budgetapp.domain.usecase.AddMoneyEntryUseCase
import com.example.budgetapp.domain.usecase.DeleteMoneyEntryUseCase
import com.example.budgetapp.domain.usecase.ObserveBudgetOverviewUseCase

class BudgetViewModelFactory(context: Context) : ViewModelProvider.Factory {
    private val repository = LocalBudgetRepository(context.applicationContext)

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(BudgetViewModel::class.java)) {
            return BudgetViewModel(
                observeBudgetOverview = ObserveBudgetOverviewUseCase(repository),
                addMoneyEntry = AddMoneyEntryUseCase(repository),
                deleteMoneyEntry = DeleteMoneyEntryUseCase(repository),
            ) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
    }
}

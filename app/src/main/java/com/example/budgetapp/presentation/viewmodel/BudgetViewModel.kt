package com.example.budgetapp.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.budgetapp.domain.model.BudgetBucket
import com.example.budgetapp.domain.model.BudgetOverview
import com.example.budgetapp.domain.model.EntryType
import com.example.budgetapp.domain.usecase.AddMoneyEntryUseCase
import com.example.budgetapp.domain.usecase.DeleteMoneyEntryUseCase
import com.example.budgetapp.domain.usecase.ObserveBudgetOverviewUseCase
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class BudgetViewModel(
    observeBudgetOverview: ObserveBudgetOverviewUseCase,
    private val addMoneyEntry: AddMoneyEntryUseCase,
    private val deleteMoneyEntry: DeleteMoneyEntryUseCase,
) : ViewModel() {
    val overview: StateFlow<BudgetOverview> = observeBudgetOverview()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), BudgetOverview.Empty)

    fun addEntry(type: EntryType, title: String, amount: Double, bucket: BudgetBucket) {
        viewModelScope.launch { addMoneyEntry(type, title, amount, bucket) }
    }

    fun deleteEntry(id: String) {
        viewModelScope.launch { deleteMoneyEntry(id) }
    }
}

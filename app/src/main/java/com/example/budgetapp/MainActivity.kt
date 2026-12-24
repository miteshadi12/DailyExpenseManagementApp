package com.example.budgetapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.ViewModelProvider
import com.example.budgetapp.presentation.ui.BudgetApp
import com.example.budgetapp.presentation.viewmodel.BudgetViewModel
import com.example.budgetapp.presentation.viewmodel.BudgetViewModelFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val viewModel = ViewModelProvider(this, BudgetViewModelFactory(applicationContext))[BudgetViewModel::class.java]
        setContent { BudgetApp(viewModel) }
    }
}

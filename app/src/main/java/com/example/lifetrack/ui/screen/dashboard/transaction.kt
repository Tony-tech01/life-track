package com.example.lifetrack.ui.screen.dashboard

import java.text.NumberFormat
import java.util.Locale

data class Transaction(
    val id: Int,
    val title: String,
    val category: String,
    val amount: Long,
    val isIncome: Boolean,
)

data class DashboardUiState(
    val name: String = "K1",
    val balance: Long = 7250,
    val income: Long = 15000,
    val expenses: Long = 7750,
    val savings: Long = 7250,
    val budget: Long = 10000,
    val goalName: String = "Buy a new laptop",
    val goalSaved: Long = 12000,
    val goalTarget: Long = 45000,
    val transactions: List<Transaction> = listOf(
        Transaction(1, "M-Pesa received", "Income", 1000, true),
        Transaction(2, "Lunch", "Food", 150, false),
        Transaction(3, "Matatu transport", "Transport", 50, false)
    )
)

private fun money(amount: Long): String {
    return "Ksh ${NumberFormat.getNumberInstance(Locale.US).format(amount)}"
}


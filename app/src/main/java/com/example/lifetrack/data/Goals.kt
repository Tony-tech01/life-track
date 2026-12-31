package com.example.lifetrack.data

data class Goal(
    val id: Int = 0,
    val title: String,
    val category: String,
    val targetDate: String? = null,
    val targetAmount: Double? = null,
    val currentAmount: Double? = null
)
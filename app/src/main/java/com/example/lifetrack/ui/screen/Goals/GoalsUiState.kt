package com.example.lifetrack.ui.screen.Goals

import com.example.lifetrack.data.Goal

data class GoalsUiState(
    val goals: List<Goal> = emptyList(),
    val isLoading: Boolean = false,
    val showAddGoalSheet: Boolean = false
)
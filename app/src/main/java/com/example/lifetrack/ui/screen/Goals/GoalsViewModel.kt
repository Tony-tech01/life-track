package com.example.lifetrack.ui.screen.Goals

import androidx.lifecycle.ViewModel
import com.example.lifetrack.data.Goal
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class GoalsViewModel: ViewModel(){

    private val _uistate = MutableStateFlow(GoalsUiState())
    val uiState: StateFlow<GoalsUiState> = _uistate.asStateFlow()

    fun openAddGoalSheet(){
        _uistate.update {
            it.copy(showAddGoalSheet = true)
        }
    }

    fun closeAddGoalSheet(){
        _uistate.update {
            it.copy(showAddGoalSheet = false)
        }
    }

    fun addGoal(
        title: String,
        category: String,
        targetDate: String,
        targetAmount: Double?,
        currentAmount: Double?
    ){
        if (title.isBlank()) return

        val newGoal = Goal(
            id = System.currentTimeMillis().toInt(),
            title = title.trim(),
            category = category,
            targetDate = targetDate.ifBlank{null},
            targetAmount = targetAmount,
            currentAmount = currentAmount
        )

        _uistate.update { currentState ->
            currentState.copy(
                goals = currentState.goals + newGoal,
                showAddGoalSheet = false
            )
        }
    }

    fun deleteGoal(goalId: Int){
        _uistate.update { currentState ->
            currentState.copy(
                goals = currentState.goals.filterNot { it.id == goalId }
            )
        }
    }
}

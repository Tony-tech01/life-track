package com.example.lifetrack.ui.screen.Goals

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.lifetrack.ui.components.GoalCard
import com.example.lifetrack.ui.screen.dashboard.DashboardUiState

@Composable
fun Goals(
    navController: NavController,
    uiState: DashboardUiState = DashboardUiState(),
    modifier: Modifier
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(20.dp)
    ) {
        item {
            GoalCard(uiState)
        }

    }


}
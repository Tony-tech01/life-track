package com.example.lifetrack.ui.screen.dashboard

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.NavDestination
import com.example.lifetrack.data.BottomNavItem
import com.example.lifetrack.data.GoalBottomSheet
import com.example.lifetrack.ui.screen.Goals.GoalsViewModel

@Composable
fun DashboardBottomBar(
    navController: NavController,
    currentDestination: NavDestination?,
    viewModel: GoalsViewModel = viewModel()
){
    val items = listOf(
        BottomNavItem.Home,
        BottomNavItem.Goals,
        BottomNavItem.Transactions,
        BottomNavItem.Profile
    )
    val uiState by viewModel.uiState.collectAsState()




    NavigationBar {
        items.forEachIndexed { index, item ->

            if (index == 2) {
                Box(
                    modifier = Modifier.padding(horizontal = 8.dp),
                    contentAlignment = Alignment.Center
                ) {
                    FloatingActionButton(
                        onClick = { viewModel.openAddGoalSheet() },
                        modifier = Modifier.size(40.dp),
                        shape = CircleShape,
                        containerColor = MaterialTheme.colorScheme.primary,
                        contentColor = MaterialTheme.colorScheme.onPrimary
                    ) {
                        Icon(
                            imageVector = Icons.Default.Add,
                            contentDescription = "Add Transaction"
                        )
                    }
                }
            }

            val isSelected = currentDestination?.route == item.route

            NavigationBarItem(selected = isSelected, onClick = {
                if (!isSelected) {
                    navController.navigate(item.route) {
                        popUpTo(navController.graph.startDestinationId) {
                            saveState = true
                        }
                        launchSingleTop = true
                        restoreState = true
                    }
                }
            }, icon = {
                Icon(
                    item.icon,
                    item.label
                )
            }, label = {
                item.label
            })

        }
    }
    if (uiState.showAddGoalSheet) {
        GoalBottomSheet(
            onDismiss = { viewModel.closeAddGoalSheet() },
            onSaveGoal = { title, category, targetDate, targetAmount, currentAmount ->
                viewModel.addGoal(title, category, targetDate, targetAmount, currentAmount)
            }
        )
    }

}
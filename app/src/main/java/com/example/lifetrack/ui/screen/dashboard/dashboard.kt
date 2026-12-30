package com.example.lifetrack.ui.screen.dashboard

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalanceWallet
import androidx.compose.material.icons.filled.Savings
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.lifetrack.data.BottomNavItem
import com.example.lifetrack.ui.components.BalanceCard
import com.example.lifetrack.ui.components.GoalCard
import com.example.lifetrack.ui.components.OverviewCard
import com.example.lifetrack.ui.components.SectionHeader
import com.example.lifetrack.ui.components.TransactionItem
import com.example.lifetrack.ui.components.money

@ExperimentalMaterial3Api
@Composable
fun DashBoard(
    uiState: DashboardUiState = DashboardUiState(),
    navController: NavController,
    modifier: Modifier
){

    LazyColumn(
            modifier = Modifier
                .fillMaxSize(),
            contentPadding = PaddingValues(20.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ){

        item {
                BalanceCard(uiState)
            }

            item {
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    OverviewCard(
                        "Savings",
                        amount = money(uiState.savings),
                        subtitle = "your Savings",
                        modifier = Modifier.weight(1f),
                        icon = Icons.Default.Savings
                    )
                    OverviewCard(
                        "Budget Used",
                        amount = "${
                            if (uiState.budget > 0)
                                (uiState.expenses * 100 / uiState.budget)
                            else 0
                        }%",
                        subtitle = "Monthly budget",
                        modifier = Modifier.weight(1f),
                        icon = Icons.Default.AccountBalanceWallet
                    )
                }
            }

            item {
                SectionHeader(
                    "Recent Transactions",
                    action = "View all",
                    onClick = {
                        navController.navigate(BottomNavItem.Transactions.route)
                    }
                )
            }

            items(uiState.transactions, key = {it.id}){transaction ->
                TransactionItem(transaction)
            }

            item {
                SectionHeader(
                    "My target",
                    action = "View all",
                    onClick = { navController.navigate(BottomNavItem.Transactions.route) }
                )
            }

            item{
                GoalCard(uiState)
            }

        }


}
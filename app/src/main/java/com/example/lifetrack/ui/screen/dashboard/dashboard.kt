package com.example.lifetrack.ui.screen.dashboard

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalanceWallet
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Savings
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lifetrack.ui.components.BalanceCard
import com.example.lifetrack.ui.components.OverviewCard
import com.example.lifetrack.ui.components.SectionHeader
import com.example.lifetrack.ui.components.TransactionItem
import com.example.lifetrack.ui.components.money
import com.example.lifetrack.ui.theme.Background
import com.example.lifetrack.ui.theme.PrimaryGreen
import com.example.lifetrack.ui.theme.PrimaryText
import com.example.lifetrack.ui.theme.SecondaryText

@Composable
fun DashBoard(
    uiState: DashboardUiState = DashboardUiState(),
    onAddClick: () -> Unit = {},
    onTransactionsClick: () -> Unit ={},
    onGoalsClick: () -> Unit ={},
    onProfileClick: () -> Unit ={}
){
    Scaffold(
        containerColor = Background,
        bottomBar ={
            DashboardBottomBar(
                onAddClick = onAddClick,
                onTransactionsClick = onTransactionsClick,
                onGoalsClick = onGoalsClick,
                onProfileClick = onProfileClick
            )
       }
    ) {padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentPadding = PaddingValues(20.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ){
            item{
                Row(
                    modifier = Modifier
                        .fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ){
                    Column{
                        Text(
                            "LifeTrack",
                            color = PrimaryGreen,
                            fontSize = 23.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            "Dream . Plan. Achieve",
                            color = SecondaryText,
                            fontSize = 11.sp
                        )
                    }
                    IconButton(onClick = {}){
                        Icon(
                            Icons.Default.Notifications,
                            contentDescription = "Notifications",
                            tint = PrimaryText
                        )
                    }
                }
            }

            item{
                Column{
                    Text(
                        "Good Morning, ${uiState.name}\uD83D\uDC4B",
                        color = PrimaryText,
                        fontSize = 23.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        "Keep Moving Forward",
                        color = PrimaryText,
                        fontSize = 13.sp
                    )
                }
            }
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
                    onClick = onTransactionsClick
                )
            }

            items(uiState.transactions, key = {it.id}){transaction ->
                TransactionItem(transaction)
            }

        }

    }

}
package com.example.lifetrack.ui.screen.transaction

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.lifetrack.ui.components.BalanceCard
import com.example.lifetrack.ui.components.TransactionItem
import com.example.lifetrack.ui.screen.dashboard.DashboardUiState
import com.example.lifetrack.ui.screen.dashboard.Transaction
import com.example.lifetrack.ui.theme.PrimaryGreen
import com.example.lifetrack.ui.theme.SecondaryText

@Composable
fun TransactionDateRow(
    dates: List<String>,
    selectedDate: String,
    onDateSelected: (String) -> Unit,
    modifier: Modifier = Modifier
){
    LazyRow(
        modifier = modifier.fillMaxWidth(),
        contentPadding = PaddingValues(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ){
        items(dates){ date ->
            val isSelected = date == selectedDate

            FilterChip(
                selected = isSelected,
                onClick = { onDateSelected(date) },
                label = { Text(text = date) }
            )
        }
    }
}

@Composable
fun TransactionCard(transaction: Transaction) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column {
            Text(text = transaction.title,
                style = MaterialTheme.typography.titleMedium,
                color = SecondaryText)
            Text(
                text = "${transaction.category} • ${transaction.date}",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        val prefix = if (transaction.isIncome) "+" else "-"
        val amountColor = if (transaction.isIncome) Color(0xFF2E7D32) else MaterialTheme.colorScheme.error

        Text(
            text = "$prefix KES ${transaction.amount}",
            style = MaterialTheme.typography.titleMedium,
            color = amountColor
        )
    }
}



@ExperimentalMaterial3Api
@Composable
fun TransactionPage(
    uiState: DashboardUiState = DashboardUiState(),
    navController: NavController,
    modifier: Modifier,
    transactions: List<Transaction>
) {
    val availableDates = remember(transactions){
        listOf("All")+ transactions.map{it.date}.distinct()
    }

    var selectedDate by remember { mutableStateOf("All") }
    val filteredTransactions = remember(selectedDate, transactions){
        if (selectedDate == "All"){
            transactions
        } else{
            transactions.filter {it.date == selectedDate}
        }
    }

    LazyColumn(
            modifier = Modifier
                .fillMaxSize(),
            contentPadding = PaddingValues(20.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {

        item {
            BalanceCard(uiState)
        }
        item{
            Text(
                text = "Transactions",
                style = MaterialTheme.typography.titleLarge,
                color = SecondaryText
            )
        }

        item{
            TransactionDateRow(
                dates = availableDates,
                selectedDate = selectedDate,
                onDateSelected = {selectedDate = it}
            )
        }

        items(
            items = filteredTransactions,
            key = {it.id}
        ){transaction ->
            TransactionCard(transaction= transaction)
        }

    }
}
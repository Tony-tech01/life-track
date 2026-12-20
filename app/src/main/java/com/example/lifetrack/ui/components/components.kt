package com.example.lifetrack.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DirectionsBus
import androidx.compose.material.icons.filled.Receipt
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.lifetrack.data.BottomNavItem
import com.example.lifetrack.ui.screen.dashboard.DashBoard
import com.example.lifetrack.ui.screen.dashboard.DashboardUiState
import com.example.lifetrack.ui.screen.dashboard.Transaction
import com.example.lifetrack.ui.theme.CardColor
import com.example.lifetrack.ui.theme.ExpenseRed
import com.example.lifetrack.ui.theme.PrimaryGreen
import com.example.lifetrack.ui.theme.PrimaryText
import com.example.lifetrack.ui.theme.SecondaryText
import java.text.NumberFormat
import java.util.Locale

@Composable
fun BottomItem(
    label: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    selected: Boolean,
    onClick: () -> Unit
){
    Column(
        modifier = Modifier
            .clickable(onClick = onClick)
            .padding(horizontal = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        Icon(
            icon,
            contentDescription = label,
            tint = if(selected) PrimaryGreen else SecondaryText
        )
        Text(
            label,
            color = if(selected) PrimaryGreen else SecondaryText,
            fontSize = 10.sp
        )
    }
}

fun money(amount: Long): String {
    return "Ksh ${NumberFormat.getNumberInstance(Locale.US).format(amount)}"
}

@Composable
fun BalanceCard(state: DashboardUiState){
    var visible by remember{ mutableStateOf(true) }

    Card(
        shape = RoundedCornerShape(22.dp),
        colors =  CardDefaults.cardColors(containerColor = Color(0xFF103D32)),
        border = BorderStroke(1.dp, PrimaryGreen.copy(alpha = 0.35f))
    ){
        Column(modifier = Modifier.padding(20.dp)){
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ){
                Text(
                    "Total Balance",
                    color = SecondaryText,
                    fontSize = 12.sp
                )

                IconButton(
                    onClick = {visible = !visible},
                    modifier = Modifier.size(24.dp)
                ) {
                    Icon(
                        if (visible)
                            Icons.Default.Visibility
                        else
                            Icons.Default.VisibilityOff,
                        contentDescription = "Toggle Balance Visibility",
                        tint = PrimaryGreen
                    )
                }
            }
            Text(
                if (visible)
                    money(state.balance)
                else
                    "Ksh ****",
                color = PrimaryText,
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(22.dp))
            HorizontalDivider(color = Color.White.copy(alpha = 0.15f))
            Spacer(Modifier.height(16.dp))

            Row(modifier = Modifier.fillMaxWidth()){
                Column(Modifier.weight(1f)){
                    Text("Income",color = SecondaryText)
                    Text(
                        money(state.income),
                        color = PrimaryGreen,
                        fontWeight = FontWeight.Bold
                    )
                }
                Column(Modifier.weight(1f)){
                    Text("Expenses",color = SecondaryText)
                    Text(
                        money(state.expenses),
                        color = ExpenseRed,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

@Composable
fun OverviewCard(
    title: String,
    amount: String,
    subtitle: String,
    modifier: Modifier = Modifier,
    icon: androidx.compose.ui.graphics.vector.ImageVector
){
    ElevatedCard(modifier = modifier,
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = CardColor))
    {
        Row(modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(20.dp)
        ){
            Icon(
                icon,
                contentDescription = null,
                tint = PrimaryGreen
            )
            Column(){
                Text(
                    title,
                    color = SecondaryText,
                    fontSize = 12.sp
                )

                Text(
                    amount,
                    color = PrimaryText,
                    fontWeight  = FontWeight.Bold,
                    fontSize = 17.sp
                )

                Text(
                    subtitle,
                    color = SecondaryText,
                    fontSize = 10.sp
                )
            }

        }
    }
}

@Composable
fun SectionHeader(
    title: String,
    action: String,
    onClick: () -> Unit
){
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ){
        Text(
            title,
            color = PrimaryText,
            fontSize = 17.sp,
            fontWeight = FontWeight.Bold
        )
        TextButton(onClick = onClick) {
            Text(action, color = PrimaryGreen)
        }
    }
}

@Composable
fun TransactionItem(transaction: Transaction){
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 5.dp),
        verticalAlignment = Alignment.CenterVertically
    ){
        Box(
            modifier = Modifier
                .size(42.dp)
                .clip(CircleShape)
                .background(CardColor),
            contentAlignment = Alignment.Center
        ){
            Icon(
                when (transaction.category){
                    "Food" -> Icons.Default.Restaurant
                    "Transport" -> Icons.Default.DirectionsBus
                    else -> Icons.Default.Receipt
                },
                contentDescription = null,
                tint = PrimaryGreen
            )
        }

        Spacer(Modifier.width(12.dp))

        Column(Modifier.weight(1f)){
            Text(
                transaction.title,
                color = PrimaryText,
                fontWeight = FontWeight.Medium
            )

            Text(
                transaction.category,
                color = SecondaryText,
                fontSize = 12.sp
            )
        }

        Text(
           (if (transaction.isIncome) "+" else "-")+
            money(transaction.amount),
            color = if (transaction.isIncome)
                        PrimaryGreen
                    else
                        ExpenseRed,
            fontWeight = FontWeight.Bold,
            fontSize = 13.sp
        )
    }
}

@Composable
fun AppNavGraph(navController: NavHostController, modifier: Modifier) {
    NavHost(navController = navController, startDestination = BottomNavItem.Home.route) {
        composable(BottomNavItem.Home.route) {
            DashBoard(navController = navController)
        }
    }
}




































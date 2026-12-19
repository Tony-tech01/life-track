package com.example.lifetrack.ui.screen.dashboard

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.lifetrack.ui.components.BottomItem
import com.example.lifetrack.ui.theme.CardColor
import androidx.compose.material.icons.filled.Receipt
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Flag
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import com.example.lifetrack.ui.theme.Background
import com.example.lifetrack.ui.theme.PrimaryGreen

@Composable
fun DashboardBottomBar(
    onAddClick: () -> Unit,
    onTransactionsClick:() -> Unit,
    onGoalsClick: () ->Unit,
    onProfileClick: () -> Unit
){
    Surface(
        color = CardColor,
        tonalElevation = 4.dp
    ){
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
                .height(70.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceEvenly
        ){

                BottomItem("Home", Icons.Default.Home, true){}
                BottomItem("money", Icons.Default.Receipt, false, onTransactionsClick)
                FloatingActionButton(
                    onClick = onAddClick,
                    modifier = Modifier.size(50.dp),
                    shape = CircleShape,
                    containerColor = PrimaryGreen,
                    contentColor = Background
                ) {
                    Icon(
                        Icons.Default.Add,
                        contentDescription = "Add Transaction"
                    )
                }
                BottomItem("Goals", Icons.Default.Flag, false, onGoalsClick)
                BottomItem("Profile", Icons.Default.Person, false, onProfileClick)

        }
    }
}
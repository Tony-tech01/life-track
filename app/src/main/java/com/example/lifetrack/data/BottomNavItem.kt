package com.example.lifetrack.data

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Flag
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Receipt

sealed class BottomNavItem(
    val route: String,
    val icon: androidx.compose.ui.graphics.vector.ImageVector,
    val label: String
) {
    data object Home : BottomNavItem(
        route = "home",
        icon = Icons.Default.Home,
        label = "Home"
    )

    data object Transactions : BottomNavItem(
        route = "transactions",
        icon = Icons.Default.Receipt,
        label = "Transaction"
    )

    data object Goals : BottomNavItem(
        route = "goals",
        icon = Icons.Default.Flag,
        label = "Goals"
    )

    data object Profile : BottomNavItem(
        route = "profile",
        icon = Icons.Default.Person,
        label = "Profile"
    )
}
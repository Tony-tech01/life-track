package com.example.lifetrack

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.lifetrack.data.BottomNavItem
import com.example.lifetrack.ui.components.AppNavGraph
import com.example.lifetrack.ui.components.LifeTrackTopBar
import com.example.lifetrack.ui.screen.dashboard.DashboardBottomBar
import com.example.lifetrack.ui.theme.Background
import com.example.lifetrack.ui.theme.LifeTrackTheme

class MainActivity: ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        val splashScreen = installSplashScreen()
        super.onCreate(savedInstanceState)

        setContent{
            LifeTrackTheme {
                val navController = rememberNavController()
                val navBackStackEntry = navController.currentBackStackEntryAsState()
                val currentDestination = navBackStackEntry.value?.destination

                val bottomBarRoutes = listOf(
                    BottomNavItem.Home.route,
                    BottomNavItem.Transactions.route,
                    BottomNavItem.Goals.route,
                    BottomNavItem.Profile.route,
                )
                val showBottomBar = currentDestination?.hierarchy?.any {
                    it.route in bottomBarRoutes
                } == true

                Scaffold(
                    containerColor = Background,
                    topBar = {
                        LifeTrackTopBar()
                    },

                    bottomBar = {
                        if (showBottomBar) {
                            DashboardBottomBar(
                                navController = navController,
                                currentDestination = currentDestination,
                                onAddClick = {
//                                    navController.navigate(BottomNavItem.Add.route)
                                }
                            )
                        }
                    }
                ) { innerPadding ->
                    AppNavGraph(
                        navController = navController,
                        modifier = Modifier.padding(innerPadding)
                    )

                }
            }


        }
    }
}
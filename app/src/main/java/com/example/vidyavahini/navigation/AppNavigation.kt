package com.example.vidyavahini.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.*
import com.example.vidyavahini.screens.*
import com.example.vidyavahini.screens.MapScreen
import com.example.vidyavahini.screens.AdminScreen

data class BottomNavItem(
    val route: String,
    val title: String,
    val icon: androidx.compose.ui.graphics.vector.ImageVector
)

@Composable
fun AppNavigation(navController: NavHostController) {

    val bottomNavItems = listOf(
        BottomNavItem(
            route = "home",
            title = "Home",
            icon = Icons.Default.Home
        ),

        BottomNavItem(
            route = "alerts",
            title = "Alerts",
            icon = Icons.Default.Notifications
        ),

        BottomNavItem(
            route = "profile",
            title = "Profile",
            icon = Icons.Default.Person
        )
    )

    Scaffold(

        bottomBar = {

            val navBackStackEntry by navController.currentBackStackEntryAsState()

            val currentRoute =
                navBackStackEntry?.destination?.route

            if (
                currentRoute == "home" ||
                currentRoute == "alerts" ||
                currentRoute == "profile"
            ) {

                NavigationBar(
                    containerColor = androidx.compose.ui.graphics.Color(0xFF0F172A)
                ) {

                    bottomNavItems.forEach { item ->

                        NavigationBarItem(

                            selected = currentRoute == item.route,

                            onClick = {

                                navController.navigate(item.route) {

                                    popUpTo(navController.graph.findStartDestination().id)

                                    launchSingleTop = true

                                    restoreState = true
                                }
                            },

                            icon = {
                                Icon(
                                    imageVector = item.icon,
                                    contentDescription = item.title
                                )
                            },

                            label = {
                                Text(item.title)
                            },

                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = androidx.compose.ui.graphics.Color.White,
                                selectedTextColor = androidx.compose.ui.graphics.Color.White,
                                indicatorColor = androidx.compose.ui.graphics.Color(0xFF2563EB),

                                unselectedIconColor = androidx.compose.ui.graphics.Color.Gray,
                                unselectedTextColor = androidx.compose.ui.graphics.Color.Gray
                            )
                        )
                    }
                }
            }
        }

    ) { paddingValues ->

        NavHost(
            navController = navController,

            startDestination = "splash",

            modifier = Modifier.padding(paddingValues)
        ) {

            composable("splash") {
                SplashScreen(navController)
            }

            composable("login") {
                LoginScreen(navController)
            }

            composable("signup") {
                SignupScreen(navController)
            }

            composable("route") {
                RouteScreen(navController)
            }

            composable("home") {
                HomeScreen(navController)
            }
            composable("map") { MapScreen(navController) }

            composable("alerts") {
                AlertsScreen(navController)
            }

            composable("profile") {
                ProfileScreen(navController)
            }

            composable("admin") { AdminScreen(navController) }
        }
    }
}
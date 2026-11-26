package com.runnexa.app.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.PlayCircle
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.runnexa.app.data.repository.ActivityRepository
import com.runnexa.app.ui.screens.ActivityDetailScreen
import com.runnexa.app.ui.screens.ComingSoonScreen
import com.runnexa.app.ui.screens.HistoryScreen
import com.runnexa.app.ui.screens.HomeScreen
import com.runnexa.app.ui.theme.RunnexaColors

private data class TabItem(val route: String, val label: String, val icon: ImageVector)

private val tabs = listOf(
    TabItem("home", "Home", Icons.Filled.Home),
    TabItem("explore", "Explore", Icons.Filled.Explore),
    TabItem("record", "Record", Icons.Filled.PlayCircle),
    TabItem("challenges", "Challenges", Icons.Filled.EmojiEvents),
    TabItem("profile", "Profile", Icons.Filled.Person),
)

@Composable
fun RunnexaNavigation(repository: ActivityRepository) {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route
    val showBottomBar = tabs.any { it.route == currentRoute } || currentRoute == "history"

    Scaffold(
        containerColor = RunnexaColors.Background,
        bottomBar = {
            if (showBottomBar) {
                NavigationBar(containerColor = RunnexaColors.Surface, contentColor = RunnexaColors.TextPrimary) {
                    tabs.forEach { tab ->
                        NavigationBarItem(
                            selected = currentRoute == tab.route,
                            onClick = {
                                navController.navigate(tab.route) {
                                    popUpTo("home") { saveState = true }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            icon = { Icon(tab.icon, contentDescription = tab.label) },
                            label = { Text(tab.label) },
                        )
                    }
                }
            }
        },
    ) { innerPadding ->
        NavHost(navController = navController, startDestination = "home", modifier = androidx.compose.ui.Modifier.padding(innerPadding)) {
            composable("home") {
                HomeScreen(
                    repository = repository,
                    onOpenHistory = { navController.navigate("history") },
                    onOpenActivity = { id -> navController.navigate("activity/$id") },
                    onOpenRecord = { navController.navigate("record") },
                )
            }
            composable("history") {
                HistoryScreen(repository = repository, onOpenActivity = { id -> navController.navigate("activity/$id") })
            }
            composable("activity/{activityId}", arguments = listOf(navArgument("activityId") { type = NavType.StringType })) { entry ->
                val id = entry.arguments?.getString("activityId").orEmpty()
                ActivityDetailScreen(activityId = id, repository = repository, onBack = { navController.popBackStack() })
            }
            composable("explore") {
                ComingSoonScreen("Explore", "Discover routes and the RUNNEXA community. Route discovery is planned for a later milestone.")
            }
            composable("record") {
                ComingSoonScreen("Record activity", "The GPS recording screen is being implemented in Group 3. No recording controls are shown until GPS tracking is ready.")
            }
            composable("challenges") {
                ComingSoonScreen("Challenges", "XP, challenges and leaderboards are planned for a later milestone.")
            }
            composable("profile") {
                ComingSoonScreen("Your profile", "Your personal profile and social settings are planned for a later milestone.")
            }
        }
    }
}

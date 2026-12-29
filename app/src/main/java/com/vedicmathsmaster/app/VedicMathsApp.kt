package com.vedicmathsmaster.app

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Calculate
import androidx.compose.material.icons.rounded.GridOn
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.Route
import androidx.compose.material.icons.rounded.Speed
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.vedicmathsmaster.app.data.ProgressStore
import com.vedicmathsmaster.app.data.SutraCatalog
import com.vedicmathsmaster.app.model.LabMethod
import com.vedicmathsmaster.app.model.PracticeMode
import com.vedicmathsmaster.app.model.SessionType
import com.vedicmathsmaster.app.ui.screens.HomeScreen
import com.vedicmathsmaster.app.ui.screens.LabScreen
import com.vedicmathsmaster.app.ui.screens.PracticeScreen
import com.vedicmathsmaster.app.ui.screens.QuizScreen
import com.vedicmathsmaster.app.ui.screens.StatsScreen
import com.vedicmathsmaster.app.ui.screens.SutraDetailScreen
import com.vedicmathsmaster.app.ui.screens.SutrasScreen
import com.vedicmathsmaster.app.ui.screens.TablesScreen
import com.vedicmathsmaster.app.ui.theme.VedicMathsTheme

private enum class TopTab(val route: String, val label: String, val icon: ImageVector) {
    LEARN("home", "Learn", Icons.Rounded.Route),
    LIBRARY("sutras", "Library", Icons.Rounded.MenuBook),
    TABLES("tables", "Tables", Icons.Rounded.GridOn),
    PRACTICE("practice", "Practice", Icons.Rounded.Speed),
    LAB("lab", "Lab", Icons.Rounded.Calculate)
}

@Composable
fun VedicMathsApp() {
    val context = LocalContext.current
    val progressStore = remember { ProgressStore(context.applicationContext) }
    val progress by progressStore.progress.collectAsStateWithLifecycle()
    val navController = rememberNavController()
    var activeLabMethod by remember { mutableStateOf(LabMethod.SQUARE_ENDING_5) }

    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route
    val showBottomBar = TopTab.entries.any { it.route == currentRoute }

    val navigateTab: (TopTab) -> Unit = { tab ->
        if (currentRoute != tab.route) {
            navController.navigate(tab.route) {
                popUpTo(TopTab.LEARN.route) { saveState = true }
                launchSingleTop = true
                restoreState = true
            }
        }
    }

    VedicMathsTheme(themePreference = progress.darkModePreference) {
        Scaffold(
            bottomBar = {
                if (showBottomBar) {
                    NavigationBar {
                        TopTab.entries.forEach { tab ->
                            NavigationBarItem(
                                selected = currentRoute == tab.route,
                                onClick = { navigateTab(tab) },
                                icon = { Icon(tab.icon, contentDescription = tab.label) },
                                label = { Text(tab.label, maxLines = 1) }
                            )
                        }
                    }
                }
            }
        ) { innerPadding ->
            NavHost(
                navController = navController,
                startDestination = TopTab.LEARN.route,
                modifier = Modifier.padding(innerPadding)
            ) {
                composable(TopTab.LEARN.route) {
                    HomeScreen(
                        progress = progress,
                        bestBlitzScore = progressStore.getBestBlitzScore(),
                        bestAvgSpeed = progressStore.getBestAvgSpeedSeconds(),
                        onOpenTables = { navigateTab(TopTab.TABLES) },
                        onOpenPractice = { navigateTab(TopTab.PRACTICE) },
                        onOpenStats = { navController.navigate("stats") },
                        onStartQuickQuiz = { mode, session ->
                            navController.navigate("quiz/${mode.name}/${session.name}")
                        },
                        onOpenSutraDetail = { id -> navController.navigate("sutra/$id") }
                    )
                }

                composable(TopTab.LIBRARY.route) {
                    SutrasScreen(
                        progress = progress,
                        onOpenSutra = { id -> navController.navigate("sutra/$id") }
                    )
                }

                composable(TopTab.TABLES.route) {
                    TablesScreen(
                        onStartDrill = { mode, session ->
                            navController.navigate("quiz/${mode.name}/${session.name}")
                        }
                    )
                }

                composable(TopTab.PRACTICE.route) {
                    PracticeScreen(
                        progress = progress,
                        onStartQuiz = { mode, session ->
                            navController.navigate("quiz/${mode.name}/${session.name}")
                        }
                    )
                }

                composable(TopTab.LAB.route) {
                    LabScreen(initialMethod = activeLabMethod)
                }

                composable(
                    route = "sutra/{id}",
                    arguments = listOf(navArgument("id") { type = NavType.IntType })
                ) { entry ->
                    val sutraId = entry.arguments?.getInt("id") ?: 1
                    val sutra = SutraCatalog.byId(sutraId) ?: SutraCatalog.allSutras.first()
                    SutraDetailScreen(
                        sutra = sutra,
                        isMastered = progress.masteredSutraIds.contains(sutra.id),
                        isBookmarked = progress.bookmarkedSutraIds.contains(sutra.id),
                        onBack = { navController.popBackStack() },
                        onToggleMastered = { progressStore.toggleMastered(sutra.id) },
                        onToggleBookmark = { progressStore.toggleBookmark(sutra.id) },
                        onTryInLab = { method ->
                            activeLabMethod = method
                            navController.navigate(TopTab.LAB.route) {
                                popUpTo(TopTab.LEARN.route) { saveState = false }
                                launchSingleTop = true
                            }
                        },
                        onPractice = { mode ->
                            navController.navigate("quiz/${mode.name}/${SessionType.PRACTICE_10.name}")
                        }
                    )
                }

                composable(
                    route = "quiz/{mode}/{session}",
                    arguments = listOf(
                        navArgument("mode") { type = NavType.StringType },
                        navArgument("session") { type = NavType.StringType }
                    )
                ) { entry ->
                    val modeName = entry.arguments?.getString("mode")
                    val sessionName = entry.arguments?.getString("session")
                    val mode = PracticeMode.entries.firstOrNull { it.name == modeName } ?: PracticeMode.MIXED
                    val session = SessionType.entries.firstOrNull { it.name == sessionName } ?: SessionType.PRACTICE_10
                    QuizScreen(
                        mode = mode,
                        sessionType = session,
                        onFinishAndSave = { summary -> progressStore.recordQuizSummary(summary) },
                        onExit = { navController.popBackStack() }
                    )
                }

                composable("stats") {
                    StatsScreen(
                        progress = progress,
                        bestBlitzScore = progressStore.getBestBlitzScore(),
                        bestAvgSpeed = progressStore.getBestAvgSpeedSeconds(),
                        onSelectTheme = { progressStore.setThemePreference(it) },
                        onResetProgress = { progressStore.resetProgress() },
                        onBack = { navController.popBackStack() }
                    )
                }
            }
        }
    }
}

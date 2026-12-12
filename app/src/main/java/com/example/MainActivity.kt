package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AccessibilityNew
import androidx.compose.material.icons.outlined.FitnessCenter
import androidx.compose.material.icons.outlined.ListAlt
import androidx.compose.material.icons.outlined.Timer
import androidx.compose.material.icons.rounded.AccessibilityNew
import androidx.compose.material.icons.rounded.FitnessCenter
import androidx.compose.material.icons.rounded.ListAlt
import androidx.compose.material.icons.rounded.Pause
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.data.ExerciseCatalog
import com.example.ui.screens.BodyMapScreen
import com.example.ui.screens.ExerciseDetailScreen
import com.example.ui.screens.ExploreScreen
import com.example.ui.screens.RoutinesScreen
import com.example.ui.screens.TimerScreen
import com.example.ui.screens.formatSecondsMMSS
import com.example.ui.theme.AtlasGymTheme
import com.example.ui.theme.MonoMetricStyle
import com.example.viewmodel.AtlasViewModel
import com.example.viewmodel.TimerPhase
import com.example.viewmodel.TimerUiState

object Routes {
    const val EXPLORE = "explore"
    const val BODY_MAP = "bodymap"
    const val ROUTINES = "routines"
    const val TIMER = "timer"
    const val DETAIL = "detail/{exerciseId}"

    fun detail(exerciseId: String): String = "detail/$exerciseId"
}

private data class TopLevelDestination(
    val route: String,
    val labelRes: Int,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val testTag: String
)

private val topDestinations = listOf(
    TopLevelDestination(
        route = Routes.EXPLORE,
        labelRes = R.string.nav_explore,
        selectedIcon = Icons.Rounded.FitnessCenter,
        unselectedIcon = Icons.Outlined.FitnessCenter,
        testTag = "nav_explore"
    ),
    TopLevelDestination(
        route = Routes.BODY_MAP,
        labelRes = R.string.nav_bodymap,
        selectedIcon = Icons.Rounded.AccessibilityNew,
        unselectedIcon = Icons.Outlined.AccessibilityNew,
        testTag = "nav_bodymap"
    ),
    TopLevelDestination(
        route = Routes.ROUTINES,
        labelRes = R.string.nav_routines,
        selectedIcon = Icons.Rounded.ListAlt,
        unselectedIcon = Icons.Outlined.ListAlt,
        testTag = "nav_routines"
    ),
    TopLevelDestination(
        route = Routes.TIMER,
        labelRes = R.string.nav_timer,
        selectedIcon = Icons.Rounded.Timer,
        unselectedIcon = Icons.Outlined.Timer,
        testTag = "nav_timer"
    )
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val viewModel: AtlasViewModel = viewModel()
            val prefs by viewModel.preferences.collectAsStateWithLifecycle()

            AtlasGymTheme(darkTheme = prefs.darkThemeEnabled) {
                AtlasGymApp(viewModel = viewModel)
            }
        }
    }
}

@Composable
fun AtlasGymApp(viewModel: AtlasViewModel) {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    val prefs by viewModel.preferences.collectAsStateWithLifecycle()
    val filterState by viewModel.filterState.collectAsStateWithLifecycle()
    val filteredExercises by viewModel.filteredExercises.collectAsStateWithLifecycle()
    val timerState by viewModel.timerState.collectAsStateWithLifecycle()

    val isDetailScreen = currentRoute?.startsWith("detail/") == true
    val showMiniTimer = (timerState.isRunning || (timerState.phase != TimerPhase.IDLE && timerState.phase != TimerPhase.COMPLETED)) &&
        currentRoute != Routes.TIMER

    BoxWithConstraints(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        val useNavRail = maxWidth >= 700.dp

        Row(modifier = Modifier.fillMaxSize()) {
            if (useNavRail && !isDetailScreen) {
                NavigationRail(
                    containerColor = MaterialTheme.colorScheme.surface,
                    modifier = Modifier
                        .fillMaxHeight()
                        .windowInsetsPadding(WindowInsets.safeDrawing)
                ) {
                    Spacer(Modifier.weight(0.2f))
                    topDestinations.forEach { dest ->
                        val selected = currentRoute == dest.route
                        NavigationRailItem(
                            selected = selected,
                            onClick = { navigateToTab(navController, dest.route) },
                            icon = {
                                Icon(
                                    imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                    contentDescription = stringResource(dest.labelRes)
                                )
                            },
                            label = { Text(stringResource(dest.labelRes)) },
                            colors = NavigationRailItemDefaults.colors(
                                selectedIconColor = MaterialTheme.colorScheme.onPrimary,
                                indicatorColor = MaterialTheme.colorScheme.primary,
                                selectedTextColor = MaterialTheme.colorScheme.primary
                            ),
                            modifier = Modifier.testTag(dest.testTag)
                        )
                    }
                    Spacer(Modifier.weight(1f))
                }
            }

            Scaffold(
                modifier = Modifier.weight(1f),
                containerColor = MaterialTheme.colorScheme.background,
                contentWindowInsets = WindowInsets.safeDrawing,
                bottomBar = {
                    if (!useNavRail && !isDetailScreen) {
                        Column {
                            AnimatedVisibility(
                                visible = showMiniTimer,
                                enter = slideInVertically { it } + fadeIn(),
                                exit = slideOutVertically { it } + fadeOut()
                            ) {
                                MiniTimerBar(
                                    timerState = timerState,
                                    onToggleStartPause = viewModel::toggleStartPause,
                                    onOpenTimer = { navigateToTab(navController, Routes.TIMER) },
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                                )
                            }

                            NavigationBar(
                                containerColor = MaterialTheme.colorScheme.surface,
                                windowInsets = WindowInsets.navigationBars
                            ) {
                                topDestinations.forEach { dest ->
                                    val selected = currentRoute == dest.route
                                    NavigationBarItem(
                                        selected = selected,
                                        onClick = { navigateToTab(navController, dest.route) },
                                        icon = {
                                            Icon(
                                                imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                                contentDescription = stringResource(dest.labelRes)
                                            )
                                        },
                                        label = { Text(stringResource(dest.labelRes)) },
                                        colors = NavigationBarItemDefaults.colors(
                                            selectedIconColor = MaterialTheme.colorScheme.onPrimary,
                                            indicatorColor = MaterialTheme.colorScheme.primary,
                                            selectedTextColor = MaterialTheme.colorScheme.primary
                                        ),
                                        modifier = Modifier.testTag(dest.testTag)
                                    )
                                }
                            }
                        }
                    }
                }
            ) { innerPadding ->
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                ) {
                    NavHost(
                        navController = navController,
                        startDestination = Routes.EXPLORE,
                        modifier = Modifier.fillMaxSize()
                    ) {
                        composable(Routes.EXPLORE) {
                            ExploreScreen(
                                exercises = filteredExercises,
                                filterState = filterState,
                                favoriteIds = prefs.favoriteExerciseIds,
                                darkThemeEnabled = prefs.darkThemeEnabled,
                                onSearchChange = viewModel::setSearchQuery,
                                onMuscleSelect = viewModel::selectMuscleGroup,
                                onEquipmentSelect = viewModel::selectEquipment,
                                onToggleOnlyFavorites = viewModel::toggleOnlyFavorites,
                                onClearFilters = viewModel::clearFilters,
                                onToggleFavorite = viewModel::toggleFavorite,
                                onToggleTheme = viewModel::toggleDarkTheme,
                                onOpenExercise = { id ->
                                    navController.navigate(Routes.detail(id))
                                },
                                onOpenTimer = {
                                    navigateToTab(navController, Routes.TIMER)
                                }
                            )
                        }

                        composable(Routes.BODY_MAP) {
                            BodyMapScreen(
                                favoriteIds = prefs.favoriteExerciseIds,
                                onToggleFavorite = viewModel::toggleFavorite,
                                onOpenExercise = { id ->
                                    navController.navigate(Routes.detail(id))
                                }
                            )
                        }

                        composable(Routes.ROUTINES) {
                            RoutinesScreen(
                                routines = viewModel.routines,
                                onOpenExercise = { id ->
                                    navController.navigate(Routes.detail(id))
                                },
                                onStartRoutineTimer = { firstExercise ->
                                    viewModel.loadExerciseIntoTimer(firstExercise, startRestImmediately = false)
                                    navigateToTab(navController, Routes.TIMER)
                                }
                            )
                        }

                        composable(Routes.TIMER) {
                            TimerScreen(
                                timerState = timerState,
                                soundEnabled = prefs.timerSoundEnabled,
                                vibrationEnabled = prefs.timerVibrationEnabled,
                                onSelectMode = viewModel::setTimerMode,
                                onToggleStartPause = viewModel::toggleStartPause,
                                onReset = viewModel::resetTimer,
                                onSkipPhase = viewModel::skipPhase,
                                onAdjustRemaining = viewModel::adjustRemainingSeconds,
                                onQuickRest = viewModel::startQuickRest,
                                onUpdateWorkDuration = viewModel::updateWorkDuration,
                                onUpdateRestDuration = viewModel::updateRestDuration,
                                onUpdateTotalSets = viewModel::updateTotalSets,
                                onToggleSound = viewModel::toggleSoundEnabled,
                                onToggleVibration = viewModel::toggleVibrationEnabled,
                                onOpenLinkedExercise = { id ->
                                    navController.navigate(Routes.detail(id))
                                },
                                onClearLinkedExercise = viewModel::clearLinkedExercise
                            )
                        }

                        composable(
                            route = Routes.DETAIL,
                            arguments = listOf(navArgument("exerciseId") { type = NavType.StringType })
                        ) { backStackEntry ->
                            val exId = backStackEntry.arguments?.getString("exerciseId") ?: ""
                            val exercise = ExerciseCatalog.getExerciseById(exId)
                            if (exercise != null) {
                                ExerciseDetailScreen(
                                    exercise = exercise,
                                    isFavorite = exercise.id in prefs.favoriteExerciseIds,
                                    onBack = { navController.popBackStack() },
                                    onToggleFavorite = { viewModel.toggleFavorite(exercise.id) },
                                    onStartRestTimer = { ex ->
                                        viewModel.loadExerciseIntoTimer(ex, startRestImmediately = true)
                                        navigateToTab(navController, Routes.TIMER)
                                    },
                                    onLoadIntervalTimer = { ex ->
                                        viewModel.loadExerciseIntoTimer(ex, startRestImmediately = false)
                                        navigateToTab(navController, Routes.TIMER)
                                    }
                                )
                            }
                        }
                    }

                    // Show floating mini-timer on wide screens or detail screen when active
                    if (showMiniTimer && (useNavRail || isDetailScreen)) {
                        MiniTimerBar(
                            timerState = timerState,
                            onToggleStartPause = viewModel::toggleStartPause,
                            onOpenTimer = { navigateToTab(navController, Routes.TIMER) },
                            modifier = Modifier
                                .align(Alignment.BottomCenter)
                                .padding(horizontal = 16.dp, vertical = 12.dp)
                        )
                    }
                }
            }
        }
    }
}

private fun navigateToTab(navController: NavHostController, route: String) {
    navController.navigate(route) {
        popUpTo(navController.graph.findStartDestination().id) {
            saveState = true
        }
        launchSingleTop = true
        restoreState = true
    }
}

@Composable
private fun MiniTimerBar(
    timerState: TimerUiState,
    onToggleStartPause: () -> Unit,
    onOpenTimer: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surfaceContainerHigh,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.6f)),
        shadowElevation = 6.dp,
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(18.dp))
            .clickable(onClick = onOpenTimer)
            .testTag("mini_timer_bar")
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(10.dp)
                        .clip(CircleShape)
                        .background(
                            if (timerState.phase == TimerPhase.WORK) MaterialTheme.colorScheme.primary
                            else MaterialTheme.colorScheme.secondary
                        )
                )
                Spacer(Modifier.width(10.dp))
                Column {
                    Text(
                        text = timerState.phase.label,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = timerState.linkedExercise?.name ?: "Serie ${timerState.currentSet} de ${timerState.totalSets}",
                        style = MaterialTheme.typography.bodySmall,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }

            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = formatSecondsMMSS(timerState.remainingSeconds),
                    style = MonoMetricStyle,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(Modifier.width(10.dp))
                IconButton(
                    onClick = onToggleStartPause,
                    modifier = Modifier.size(40.dp),
                    colors = IconButtonDefaults.iconButtonColors(
                        containerColor = MaterialTheme.colorScheme.primary,
                        contentColor = MaterialTheme.colorScheme.onPrimary
                    )
                ) {
                    Icon(
                        imageVector = if (timerState.isRunning) Icons.Rounded.Pause else Icons.Rounded.PlayArrow,
                        contentDescription = stringResource(R.string.cd_play_pause),
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
        }
    }
}

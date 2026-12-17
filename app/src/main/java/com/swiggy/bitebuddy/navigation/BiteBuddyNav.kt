package com.swiggy.bitebuddy.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.swiggy.bitebuddy.ui.components.BiteBuddyBottomBar
import com.swiggy.bitebuddy.ui.screens.ChatScreen
import com.swiggy.bitebuddy.ui.screens.DiscoverScreen
import com.swiggy.bitebuddy.ui.screens.HomeScreen
import com.swiggy.bitebuddy.ui.screens.MatchConfirmationScreen
import com.swiggy.bitebuddy.ui.screens.MatchingScreen
import com.swiggy.bitebuddy.ui.screens.MyBitesScreen
import com.swiggy.bitebuddy.ui.screens.OnboardingScreen
import com.swiggy.bitebuddy.ui.screens.PostBiteScreen
import com.swiggy.bitebuddy.ui.screens.ProfileScreen
import com.swiggy.bitebuddy.ui.screens.SafetyCenterScreen
import com.swiggy.bitebuddy.ui.screens.SplashScreen
import com.swiggy.bitebuddy.ui.theme.WarmCream
import com.swiggy.bitebuddy.viewmodel.BiteBuddyViewModel

@Composable
fun BiteBuddyApp(
    viewModel: BiteBuddyViewModel = viewModel()
) {
    val navController = rememberNavController()
    val uiState by viewModel.uiState.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    val showBottomBar = currentRoute in setOf(
        "home", "discover", "post_bite", "my_bites", "profile"
    )

    LaunchedEffect(uiState.snackbarMessage) {
        uiState.snackbarMessage?.let { msg ->
            snackbarHostState.showSnackbar(msg)
            viewModel.consumeSnackbar()
        }
    }

    Scaffold(
        containerColor = WarmCream,
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
        bottomBar = {
            if (showBottomBar) {
                BiteBuddyBottomBar(
                    currentRoute = currentRoute,
                    onNavigate = { route ->
                        navController.navigate(route) {
                            popUpTo("home") { saveState = true }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                )
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = "splash",
            modifier = Modifier.padding(innerPadding)
        ) {
            composable("splash") {
                SplashScreen(
                    onSplashFinished = {
                        val dest = if (uiState.isOnboardingComplete) "home" else "onboarding"
                        navController.navigate(dest) {
                            popUpTo("splash") { inclusive = true }
                        }
                    }
                )
            }

            composable("onboarding") {
                OnboardingScreen(
                    onComplete = { firstName, branch, year, college, foods ->
                        viewModel.completeOnboarding(firstName, branch, year, college, foods)
                        navController.navigate("home") {
                            popUpTo("onboarding") { inclusive = true }
                        }
                    }
                )
            }

            composable("home") {
                HomeScreen(
                    uiState = uiState,
                    onSearchClick = { navController.navigate("discover") },
                    onCategoryClick = { category ->
                        viewModel.selectCategoryFilter(category)
                        navController.navigate("discover")
                    },
                    onPostBiteClick = { navController.navigate("post_bite") },
                    onDiscoverAllClick = { navController.navigate("discover") },
                    onBuddyInviteClick = { buddy ->
                        viewModel.quickInviteBuddy(buddy)
                        navController.navigate("match_confirmation")
                    },
                    onOpenChatClick = { biteId -> navController.navigate("chat/$biteId") },
                    onMyBitesClick = { navController.navigate("my_bites") },
                    onSafetyClick = { navController.navigate("safety_center") }
                )
            }

            composable("discover") {
                DiscoverScreen(
                    uiState = uiState,
                    onSearchChange = viewModel::updateSearchQuery,
                    onSelectCategory = viewModel::selectCategoryFilter,
                    onSelectAvailability = viewModel::selectAvailabilityFilter,
                    onResetFilters = viewModel::resetFilters,
                    onInviteBuddy = { buddy ->
                        viewModel.quickInviteBuddy(buddy)
                        navController.navigate("match_confirmation")
                    },
                    onBlockBuddy = viewModel::blockBuddy,
                    onReportBuddy = viewModel::reportBuddy
                )
            }

            composable("post_bite") {
                PostBiteScreen(
                    draft = uiState.biteDraft,
                    onUpdateDraft = viewModel::updateBiteDraft,
                    onFindBuddyClick = {
                        viewModel.startMatchingForDraft()
                        navController.navigate("matching")
                    }
                )
            }

            composable("matching") {
                MatchingScreen(
                    uiState = uiState,
                    onBack = { navController.popBackStack() },
                    onAcceptMatch = {
                        viewModel.acceptCurrentMatch()
                        navController.navigate("match_confirmation") {
                            popUpTo("matching") { inclusive = true }
                        }
                    },
                    onDeclineMatch = viewModel::declineCurrentMatch,
                    onPostToBoard = {
                        viewModel.postBiteToCampusBoard()
                        navController.navigate("my_bites") {
                            popUpTo("home")
                        }
                    },
                    onRetry = viewModel::startMatchingForDraft
                )
            }

            composable("match_confirmation") {
                MatchConfirmationScreen(
                    confirmedMatch = uiState.confirmedMatch,
                    onOpenChat = { biteId ->
                        navController.navigate("chat/$biteId") {
                            popUpTo("match_confirmation") { inclusive = true }
                        }
                    },
                    onViewMyBites = {
                        navController.navigate("my_bites") {
                            popUpTo("home")
                        }
                    }
                )
            }

            composable(
                route = "chat/{biteId}",
                arguments = listOf(navArgument("biteId") { type = NavType.StringType })
            ) { backStackEntry ->
                val biteId = backStackEntry.arguments?.getString("biteId").orEmpty()
                val bite = uiState.myBites.find { it.id == biteId }
                val messages = uiState.chatMessagesByBiteId[biteId].orEmpty()
                ChatScreen(
                    bite = bite,
                    messages = messages,
                    onBack = { navController.popBackStack() },
                    onSendMessage = { text -> viewModel.sendChatMessage(biteId, text) },
                    onReportBuddy = viewModel::reportBuddy
                )
            }

            composable("my_bites") {
                MyBitesScreen(
                    uiState = uiState,
                    onOpenChat = { biteId -> navController.navigate("chat/$biteId") },
                    onCompleteBite = viewModel::completeBite,
                    onPostBiteClick = { navController.navigate("post_bite") }
                )
            }

            composable("profile") {
                ProfileScreen(
                    uiState = uiState,
                    onEditProfile = viewModel::updateProfile,
                    onUpdatePrivacy = viewModel::updatePrivacySettings,
                    onOpenSafetyCenter = { navController.navigate("safety_center") }
                )
            }

            composable("safety_center") {
                SafetyCenterScreen(
                    uiState = uiState,
                    onBack = { navController.popBackStack() },
                    onUnblockBuddy = viewModel::unblockBuddy
                )
            }
        }
    }
}

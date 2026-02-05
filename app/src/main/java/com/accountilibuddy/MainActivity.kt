package com.accountilibuddy

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.accountilibuddy.ui.screens.*
import com.accountilibuddy.ui.theme.AccountibiliBuddyTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AccountibiliBuddyTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val navController = rememberNavController()
                    
                    NavHost(navController = navController, startDestination = "auth") {
                        composable("auth") { AuthScreen(navController) }
                        composable("home") { HomeScreen(navController) }
                        composable("new_challenge") { NewChallengeScreen(navController) }
                        composable("pending_requests") { PendingRequestsScreen(navController) }
                        composable("active_lock/{challengeId}") { backStackEntry ->
                            ActiveLockScreen(
                                navController,
                                backStackEntry.arguments?.getString("challengeId") ?: ""
                            )
                        }
                        composable("find_friend") { FindFriendScreen(navController) }
                    }
                }
            }
        }
    }
}
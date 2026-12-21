package com.example.classicguide

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.classicguide.data.SampleMusicRepository
import com.example.classicguide.ui.components.InterstitialAdHelper
import com.example.classicguide.ui.screens.ComposerDetailScreen
import com.example.classicguide.ui.screens.EraBrowserScreen
import com.example.classicguide.ui.theme.ClassicGuideTheme
import com.google.android.gms.ads.MobileAds

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        SampleMusicRepository.ensureLoaded(this)
        MobileAds.initialize(this) {}
        InterstitialAdHelper.preload(this)
        enableEdgeToEdge()
        setContent {
            ClassicGuideTheme {
                val navController = rememberNavController()
                NavHost(
                    navController = navController,
                    startDestination = "eras"
                ) {
                    composable("eras") {
                        EraBrowserScreen(
                            onComposerClick = { composerId ->
                                InterstitialAdHelper.onDetailNavigation(this@MainActivity)
                                navController.navigate("composer/$composerId")
                            }
                        )
                    }
                    composable(
                        route = "composer/{composerId}",
                        arguments = listOf(navArgument("composerId") { type = NavType.StringType })
                    ) { backStackEntry ->
                        val composerId = backStackEntry.arguments?.getString("composerId") ?: return@composable
                        ComposerDetailScreen(
                            composerId = composerId,
                            onBack = { navController.popBackStack() },
                            onNavigateToComposer = { targetId ->
                                navController.navigate("composer/$targetId")
                            }
                        )
                    }
                }
            }
        }
    }
}

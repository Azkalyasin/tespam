package com.example.ucp2.uicontroller

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

@Composable
fun PengelolaHalaman(navController: NavHostController = rememberNavController()) {
    NavHost(
        navController = navController,
        startDestination = "home",
        modifier = Modifier
    ) {
        // Halaman Home
        composable("home") {
            HalamanHome(
                navigateToTipeEntry = { 
                    navController.navigate("tipe_entry") 
                },
                onDetailClick = { tipeId ->
                    navController.navigate("detail_tipe/$tipeId")
                },
                navigateToMobilEntry = { 
                    navController.navigate("mobil_entry") 
                }
            )
        }

        // Halaman Entry Tipe
        composable("tipe_entry") {
            HalamanEntryTipe(
                navigateBack = { navController.popBackStack() }
            )
        }

        // Halaman Entry Mobil
        composable("mobil_entry") {
            HalamanEntryMobil(
                navigateBack = { navController.popBackStack() }
            )
        }

        // Halaman Detail Tipe dengan parameter ID
        composable(
            route = "detail_tipe/{tipeId}",
            arguments = listOf(navArgument("tipeId") {
                type = NavType.IntType
            })
        ) { backStackEntry ->
            val tipeId = backStackEntry.arguments?.getInt("tipeId")
            tipeId?.let {
                HalamanDetailTipe(
                    navigateBack = { navController.popBackStack() },
                    navigateToEditTipe = { 
                        navController.navigate("edit_tipe/$it") 
                    },
                    onMobilClick = { mobilId ->
                        navController.navigate("detail_mobil/$mobilId")
                    }
                )
            }
        }

        // Halaman Edit Tipe dengan parameter ID
        composable(
            route = "edit_tipe/{tipeId}",
            arguments = listOf(navArgument("tipeId") {
                type = NavType.IntType
            })
        ) {
            HalamanEditTipe(
                navigateBack = { navController.popBackStack() },
                onNavigateUp = { navController.navigateUp() }
            )
        }

        // Halaman Detail Mobil dengan parameter ID
        composable(
            route = "detail_mobil/{mobilId}",
            arguments = listOf(navArgument("mobilId") {
                type = NavType.IntType
            })
        ) { backStackEntry ->
            val mobilId = backStackEntry.arguments?.getInt("mobilId")
            mobilId?.let {
                HalamanDetailMobil(
                    navigateBack = { navController.popBackStack() },
                    navigateToEditMobil = {
                        navController.navigate("edit_mobil/$it")
                    }
                )
            }
        }
    }
}

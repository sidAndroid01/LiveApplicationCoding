package com.example.applicationlive.ui.theme

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController

open class Screens(val name: String) {
    object ProductsScreen: Screens("products")
}

//@Composable
//fun ProdNavHost() {
//
//    val navController = rememberNavController()
//    val landingPage = Screens.ProductsScreen.name
//
//    NavHost(
//        navController = navController,
//        initialScreen = landingPage,
//        graph = {
//            composable
//        }
//    )
//
//}
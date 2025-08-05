package com.example.fakestoreproductviewer.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.fakestoreproductviewer.details.DetailScreen
import com.example.fakestoreproductviewer.presentation.home.HomeScreen
import com.example.fakestoreproductviewer.viewmodel.ProductViewModel

@Composable
fun SetupNavGraph(
    navController: NavHostController,
    viewModel: ProductViewModel
) {
    NavHost(navController = navController, startDestination = "home") {
        composable("home") {
            HomeScreen(navController = navController, viewModel = viewModel)
        }

        composable(
            "detail/{productId}",
            arguments = listOf(navArgument("productId") { defaultValue = -1 })
        ) {
            val productId = it.arguments?.getInt("productId") ?: -1
            DetailScreen(productId = productId, products = (viewModel.state.value as? com.example.fakestoreproductviewer.core.Result.Success)?.data ?: emptyList())
        }
    }
}

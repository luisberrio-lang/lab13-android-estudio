package com.gdg.pomodorotec.ui.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarDefaults
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.gdg.pomodorotec.ui.RopaCheckViewModel
import com.gdg.pomodorotec.ui.compare.CompareScreen
import com.gdg.pomodorotec.ui.detail.ProductDetailScreen
import com.gdg.pomodorotec.ui.favorites.FavoritesScreen
import com.gdg.pomodorotec.ui.home.HomeScreen
import com.gdg.pomodorotec.ui.info.InfoScreen
import com.gdg.pomodorotec.ui.stores.StoresScreen
import com.gdg.pomodorotec.util.openStoreLocation

private enum class Destination(
    val route: String,
    val label: String,
    val iconText: String
) {
    Home("home", "Inicio", "I"),
    Compare("compare", "Comparar", "C"),
    Favorites("favorites", "Favoritos", "F"),
    Stores("stores", "Tiendas", "T"),
    Info("info", "Info", "?")
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val context = LocalContext.current
    val viewModel: RopaCheckViewModel = viewModel()
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route ?: Destination.Home.route

    Scaffold(
        bottomBar = {
            NavigationBar(
                containerColor = MaterialTheme.colorScheme.surface,
                tonalElevation = NavigationBarDefaults.Elevation
            ) {
                Destination.entries.forEach { destination ->
                    NavigationBarItem(
                        selected = currentRoute == destination.route,
                        onClick = {
                            navController.navigate(destination.route) {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        icon = { Text(destination.iconText) },
                        label = { Text(destination.label) },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = MaterialTheme.colorScheme.primary,
                            selectedTextColor = MaterialTheme.colorScheme.primary,
                            indicatorColor = MaterialTheme.colorScheme.primaryContainer
                        )
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Destination.Home.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Destination.Home.route) {
                HomeScreen(
                    onCompareClick = {
                        navController.navigate(Destination.Compare.route) {
                            launchSingleTop = true
                        }
                    }
                )
            }
            composable(Destination.Compare.route) {
                CompareScreen(
                    query = state.query,
                    selectedCategory = state.selectedCategory,
                    products = state.visibleProducts,
                    bestProductId = state.bestVisibleProductId,
                    onQueryChange = viewModel::updateQuery,
                    onCategorySelected = viewModel::selectCategory,
                    onProductClick = { itemId -> navController.navigate("detail/$itemId") },
                    onStoreClick = { item ->
                        openStoreLocation(context, "${item.storeName} ${item.location} Perú")
                    }
                )
            }
            composable(Destination.Favorites.route) {
                FavoritesScreen(
                    favorites = state.favoriteProducts,
                    bestProductId = state.bestVisibleProductId,
                    onProductClick = { itemId -> navController.navigate("detail/$itemId") },
                    onRemoveFavorite = viewModel::toggleFavorite,
                    onStoreClick = { item ->
                        openStoreLocation(context, "${item.storeName} ${item.location} Perú")
                    }
                )
            }
            composable(Destination.Stores.route) {
                StoresScreen(stores = state.stores)
            }
            composable(Destination.Info.route) {
                InfoScreen()
            }
            composable(
                route = "detail/{itemId}",
                arguments = listOf(navArgument("itemId") { type = NavType.IntType })
            ) { entry ->
                val itemId = entry.arguments?.getInt("itemId") ?: -1
                val item = viewModel.getProduct(itemId)
                ProductDetailScreen(
                    item = item,
                    isFavorite = itemId in state.favoriteIds,
                    isBestPrice = itemId == state.bestVisibleProductId,
                    onToggleFavorite = { viewModel.toggleFavorite(itemId) },
                    onStoreClick = {
                        item?.let {
                            openStoreLocation(context, "${it.storeName} ${it.location} Perú")
                        }
                    }
                )
            }
        }
    }
}

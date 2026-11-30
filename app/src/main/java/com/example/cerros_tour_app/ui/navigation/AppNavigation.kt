
package com.example.cerros_tour_app.navigation

import androidx.compose.runtime.*
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import kotlinx.coroutines.launch

import com.example.cerros_tour_app.data.Tour
import com.example.cerros_tour_app.data.tours as initialTours
import com.example.cerros_tour_app.data.local.TourDatabase
import com.example.cerros_tour_app.data.repository.TourRepository
import com.example.cerros_tour_app.data.repository.AuthRepository

import com.example.cerros_tour_app.ui.screens.LoginScreen
import com.example.cerros_tour_app.ui.screens.RegisterScreen
import com.example.cerros_tour_app.ui.screens.HomeScreen
import com.example.cerros_tour_app.ui.screens.DetailScreen
import com.example.cerros_tour_app.ui.screens.ProfileScreen

@Composable
fun AppNavigation(startDestination: String) {

    val navController = rememberNavController()
    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    // Repositorio de Room
    val repository = remember {
        TourRepository(
            TourDatabase.getDatabase(context).tourDao()
        )
    }

    // Repositorio de Firebase
    val authRepository = remember {
        AuthRepository()
    }

    // Inicializar los tours en Room si la base de datos está vacía
    LaunchedEffect(Unit) {
        repository.initializeTours(initialTours)
    }

    // Observar los tours guardados
    val tours by repository.tours.collectAsStateWithLifecycle(
        initialValue = emptyList<Tour>()
    )

    // Observar los favoritos guardados
    val favorites by repository.favorites.collectAsStateWithLifecycle(
        initialValue = emptyList<Tour>()
    )

    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {

        // LOGIN
        composable("login") {
            LoginScreen(
                onLoginClick = {
                    navController.navigate("home")
                },
                onNavigateToRegister = {
                    navController.navigate("register")
                }
            )
        }

        // REGISTRO
        composable("register") {
            RegisterScreen(
                onRegisterSuccess = {
                    navController.navigate("home") {
                        popUpTo("login") {
                            inclusive = true
                        }
                    }
                },
                onBackToLogin = {
                    navController.popBackStack()
                }
            )
        }

        // CATÁLOGO
        composable("home") {
            HomeScreen(
                onTourClick = { tourId ->
                    navController.navigate("detail/$tourId")
                },
                onProfileClick = {
                    navController.navigate("profile")
                }
            )

            // Sincronizar favoritos del usuario desde Firebase hacia Room
            LaunchedEffect(Unit) {
                if (authRepository.isLoggedIn()) {
                    authRepository.observeProfile().collect { profile ->
                        initialTours.forEach { tour ->
                            repository.updateFavorite(
                                tourId = tour.id,
                                favorite = tour.id in profile.favoriteIds
                            )
                        }
                    }
                }
            }
        }

        // PERFIL
        composable("profile") {
            ProfileScreen(
                onLogoutClick = {
                    navController.navigate("login") {
                        popUpTo("home") {
                            inclusive = true
                        }
                    }
                },
                onTourClick = { tourId ->
                    navController.navigate("detail/$tourId")
                },
                onBack = {
                    navController.popBackStack()
                }
            )
        }

        // DETALLE DEL TOUR
        composable(
            route = "detail/{tourId}",
            arguments = listOf(
                navArgument("tourId") {
                    type = NavType.IntType
                }
            )
        ) { backStackEntry ->

            val tourId = backStackEntry.arguments?.getInt("tourId")

            val selectedTour = tours.find {
                it.id == tourId
            }

            if (selectedTour != null) {

                val isFavorite = favorites.any {
                    it.id == selectedTour.id
                }

                DetailScreen(
                    tour = selectedTour,
                    isFavorite = isFavorite,
                    onToggleFavorite = {
                        scope.launch {
                            val newFavoriteState = !isFavorite

                            repository.updateFavorite(
                                selectedTour.id,
                                newFavoriteState
                            )

                            if (authRepository.isLoggedIn()) {
                                authRepository.setFavorite(
                                    selectedTour.id,
                                    newFavoriteState
                                )
                            }
                        }
                    },
                    onBack = {
                        navController.popBackStack()
                    }
                )
            }
        }
    }
}

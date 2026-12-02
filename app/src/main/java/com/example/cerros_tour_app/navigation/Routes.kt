
package com.example.cerros_tour_app.navigation

import android.widget.Toast
import androidx.compose.runtime.*
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.cerros_tour_app.data.Tour
import com.example.cerros_tour_app.data.tours
import com.example.cerros_tour_app.data.local.TourDatabase
import com.example.cerros_tour_app.data.repository.AuthRepository
import com.example.cerros_tour_app.data.repository.TourRepository
import com.example.cerros_tour_app.ui.screens.ActiveReservationsScreen
import com.example.cerros_tour_app.ui.screens.BookingScreen
import com.example.cerros_tour_app.ui.screens.ConfirmationScreen
import com.example.cerros_tour_app.ui.screens.DetailScreen
import com.example.cerros_tour_app.ui.screens.HomeScreen
import com.example.cerros_tour_app.ui.screens.LoginScreen
import com.example.cerros_tour_app.ui.screens.ProfileScreen
import com.example.cerros_tour_app.ui.screens.RegisterScreen
import com.example.cerros_tour_app.ui.screens.ReservationForm
import com.example.cerros_tour_app.ui.viewmodel.FavoritesViewModel
import com.example.cerros_tour_app.ui.viewmodel.ReservationViewModel
import com.example.cerros_tour_app.ui.viewmodel.ReservationViewModelFactory
import kotlinx.coroutines.launch

object Routes {
    const val LOGIN = "login"
    const val REGISTER = "register"
    const val HOME = "home"
    const val DETAIL = "detail/{tourId}"
    const val BOOKING = "booking/{tourId}"
    const val CONFIRMATION = "confirmation"
    const val RESERVATIONS = "reservations"
    const val PROFILE = "profile"

    fun detail(tourId: Int) = "detail/$tourId"
    fun booking(tourId: Int) = "booking/$tourId"
}

@Composable
fun AppNavigation(
    startDestination: String = Routes.LOGIN,
    navController: NavHostController = rememberNavController()
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    val database = remember {
        TourDatabase.getDatabase(context)
    }

    val repository = remember {
        TourRepository(database.tourDao())
    }

    val authRepository = remember {
        AuthRepository()
    }

    val reservationViewModel: ReservationViewModel = viewModel(
        factory = ReservationViewModelFactory(context)
    )

    val reservations by reservationViewModel.reservations.collectAsStateWithLifecycle()

    var selectedReservation by remember {
        mutableStateOf<ReservationForm?>(null)
    }

    LaunchedEffect(Unit) {
        repository.initializeTours(tours)
    }

    val savedTours by repository.tours.collectAsStateWithLifecycle(
        initialValue = emptyList<Tour>()
    )

    val favorites by repository.favorites.collectAsStateWithLifecycle(
        initialValue = emptyList<Tour>()
    )

    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {

        // INICIO DE SESIÓN
        composable(Routes.LOGIN) {
            LoginScreen(
                onLoginClick = {
                    navController.goToHomeClearingAuth()
                },
                onNavigateToRegister = {
                    navController.navigate(Routes.REGISTER)
                }
            )
        }

        // REGISTRO
        composable(Routes.REGISTER) {
            RegisterScreen(
                onRegisterSuccess = {
                    navController.goToHomeClearingAuth()
                },
                onBackToLogin = {
                    if (!navController.popBackStack()) {
                        navController.navigate(Routes.LOGIN)
                    }
                }
            )
        }

        // INICIO
        composable(Routes.HOME) {
            HomeScreen(
                onTourClick = { tourId ->
                    navController.navigate(Routes.detail(tourId))
                },
                onProfileClick = {
                    navController.navigate(Routes.PROFILE)
                }
            )

            LaunchedEffect(Unit) {
                if (authRepository.isLoggedIn()) {
                    authRepository.observeProfile().collect { profile ->
                        tours.forEach { tour ->
                            repository.updateFavorite(
                                tourId = tour.id,
                                favorite = tour.id in profile.favoriteIds
                            )
                        }
                    }
                }
            }
        }

        // PERFIL DEL USUARIO
        composable(Routes.PROFILE) {
            ProfileScreen(
                reservations = reservations,

                onLoadReservations = {
                    reservationViewModel.loadReservations()
                },

                onLogoutClick = {
                    navController.navigate(Routes.LOGIN) {
                        popUpTo(navController.graph.id) {
                            inclusive = true
                        }
                    }
                },

                onTourClick = { tourId ->
                    navController.navigate(Routes.detail(tourId))
                },

                onBack = {
                    navController.popBackStack()
                }
            )
        }

        // DETALLE DEL TOUR
        composable(
            route = Routes.DETAIL,
            arguments = listOf(
                navArgument("tourId") {
                    type = NavType.IntType
                }
            )
        ) { backStackEntry ->

            val tourId = backStackEntry.arguments?.getInt("tourId")
            val selectedTour = savedTours.find {
                it.id == tourId
            }

            if (selectedTour != null) {
                val favoritesViewModel: FavoritesViewModel = viewModel()
                val favoriteIds by favoritesViewModel.favoriteIds.collectAsState()
                val message by favoritesViewModel.message.collectAsState()

                LaunchedEffect(message) {
                    message?.let {
                        Toast.makeText(
                            context,
                            it,
                            Toast.LENGTH_SHORT
                        ).show()

                        favoritesViewModel.messageShown()
                    }
                }

                DetailScreen(
                    tour = selectedTour,
                    onBack = {
                        navController.popBackStack()
                    },
                    isFavorite = selectedTour.id in favoriteIds,
                    onToggleFavorite = {
                        favoritesViewModel.toggleFavorite(selectedTour.id)
                    },
                    onBookClick = {
                        navController.navigate(
                            Routes.booking(selectedTour.id)
                        )
                    }
                )
            }
        }

        // RESERVAR TOUR
        composable(
            route = Routes.BOOKING,
            arguments = listOf(
                navArgument("tourId") {
                    type = NavType.IntType
                }
            )
        ) { backStackEntry ->

            val tourId = backStackEntry.arguments?.getInt("tourId")
            val selectedTour = savedTours.find {
                it.id == tourId
            }

            if (selectedTour != null) {
                BookingScreen(
                    tour = selectedTour,
                    onContinue = { form ->
                        scope.launch {
                            val created = reservationViewModel.createReservation(
                                tourId = form.tourId,
                                tourName = form.tourName,
                                date = form.date,
                                time = form.time,
                                participants = form.participants,
                                pricePerPerson = form.pricePerPerson
                            )

                            if (created) {
                                selectedReservation = form
                                navController.navigate(Routes.CONFIRMATION)
                            } else {
                                Toast.makeText(
                                    context,
                                    "No se pudo crear la reserva. Inténtalo nuevamente.",
                                    Toast.LENGTH_LONG
                                ).show()
                            }
                        }
                    },
                    onViewReservations = {
                        navController.navigate(Routes.RESERVATIONS)
                    }
                )
            }
        }

        // CONFIRMACIÓN DE RESERVA
        composable(Routes.CONFIRMATION) {
            val reservation = selectedReservation

            if (reservation != null) {
                ConfirmationScreen(
                    reservation = reservation,
                    onSeeReservations = {
                        navController.navigate(Routes.RESERVATIONS) {
                            popUpTo(Routes.HOME)
                        }
                    },
                    onNewBooking = {
                        selectedReservation = null
                        navController.navigate(Routes.HOME) {
                            popUpTo(Routes.HOME) {
                                inclusive = true
                            }
                        }
                    }
                )
            }
        }

        // LISTA DE RESERVAS
        composable(Routes.RESERVATIONS) {
            ActiveReservationsScreen(
                reservations = reservations,
                onNewBooking = {
                    navController.navigate(Routes.HOME) {
                        popUpTo(Routes.HOME) {
                            inclusive = true
                        }
                    }
                },
                onBack = {
                    if (!navController.popBackStack()) {
                        navController.navigate(Routes.HOME)
                    }
                }
            )
        }
    }
}

private fun NavHostController.goToHomeClearingAuth() {
    navigate(Routes.HOME) {
        popUpTo(graph.id) {
            inclusive = true
        }
    }
}

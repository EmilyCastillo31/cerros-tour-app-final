package com.example.cerros_tour_app.ui.viewmodel


import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.cerros_tour_app.data.local.TourDatabase
import com.example.cerros_tour_app.data.repository.AuthRepository
import com.example.cerros_tour_app.ui.data.local.ReservationRepository
import com.example.cerros_tour_app.ui.viewmodell.ReservationViewModel

class ReservationViewModelFactory(
    private val context: Context
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ReservationViewModel::class.java)) {

            val database = TourDatabase.getDatabase(context)
            val repository = ReservationRepository(database.reservationDao())
            val authRepository = AuthRepository()

            @Suppress("UNCHECKED_CAST")
            return ReservationViewModel(repository, authRepository) as T
        }

        throw IllegalArgumentException("ViewModel desconocido")
    }
}

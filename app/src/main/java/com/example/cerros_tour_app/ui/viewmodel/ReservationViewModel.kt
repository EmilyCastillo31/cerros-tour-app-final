
package com.example.cerros_tour_app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cerros_tour_app.data.repository.AuthRepository
import com.example.cerros_tour_app.ui.data.local.ReservationEntity
import com.example.cerros_tour_app.ui.data.local.ReservationRepository
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.launch

class ReservationViewModel(
    private val repository: ReservationRepository,
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _reservations =
        MutableStateFlow<List<ReservationEntity>>(emptyList())

    val reservations: StateFlow<List<ReservationEntity>> =
        _reservations.asStateFlow()

    private val _message = MutableStateFlow<String?>(null)
    val message: StateFlow<String?> = _message.asStateFlow()

    private var reservationsJob: Job? = null

    // Recuperar las reservas del usuario que inició sesión.
    fun loadReservations() {
        val currentUserId = authRepository.currentUserId ?: return

        reservationsJob?.cancel()

        reservationsJob = viewModelScope.launch {
            repository.getReservationsByUser(currentUserId).collect { list ->
                _reservations.value = list
            }
        }
    }

    suspend fun createReservation(
        tourId: Int,
        tourName: String,
        date: String,
        time: String,
        participants: Int,
        pricePerPerson: Double
    ): Boolean {
        return try {
            val currentUserId = authRepository.currentUserId
                ?: throw IllegalStateException("No hay una sesión activa.")

            val reservation = ReservationEntity(
                userId = currentUserId,
                tourId = tourId,
                tourName = tourName,
                date = date,
                time = time,
                participants = participants,
                pricePerPerson = pricePerPerson,
                totalPrice = participants * pricePerPerson
            )

            repository.insertReservation(reservation)

            _message.value = "Reserva creada correctamente"
            true

        } catch (e: Exception) {
            _message.value = e.message ?: "No se pudo crear la reserva"
            false
        }
    }

    fun messageShown() {
        _message.value = null
    }
}

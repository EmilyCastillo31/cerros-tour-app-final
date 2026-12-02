package com.example.cerros_tour_app.ui.viewmodell

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cerros_tour_app.data.repository.AuthRepository
import com.example.cerros_tour_app.ui.data.local.ReservationEntity
import com.example.cerros_tour_app.ui.data.local.ReservationRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class ReservationViewModel(
    private val repository: ReservationRepository,
    private val authRepository: AuthRepository
) : ViewModel() {

    private val userId = authRepository.currentUserId

    val reservations: StateFlow<List<ReservationEntity>> =
        if (userId != null) {
            repository.getReservationsByUser(userId)
                .stateIn(
                    viewModelScope,
                    SharingStarted.WhileSubscribed(5000),
                    emptyList()
                )
        } else {
            MutableStateFlow(emptyList())
        }

    private val _message = MutableStateFlow<String?>(null)
    val message: StateFlow<String?> = _message.asStateFlow()

    fun createReservation(
        tourId: Int,
        tourName: String,
        date: String,
        time: String,
        participants: Int,
        pricePerPerson: Double
    ) {
        viewModelScope.launch {
            try {
                val currentUserId = userId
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
            } catch (e: Exception) {
                _message.value = e.message ?: "No se pudo crear la reserva"
            }
        }
    }

    fun messageShown() {
        _message.value = null
    }
}

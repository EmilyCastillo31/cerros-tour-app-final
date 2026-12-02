package com.example.cerros_tour_app.ui.data.local


import kotlinx.coroutines.flow.Flow

class ReservationRepository(
    private val reservationDao: ReservationDao
) {

    suspend fun insertReservation(reservation: ReservationEntity) {
        reservationDao.insertReservation(reservation)
    }

    fun getReservationsByUser(userId: String): Flow<List<ReservationEntity>> {
        return reservationDao.getReservationsByUser(userId)
    }

    suspend fun getReservationById(reservationId: Int): ReservationEntity? {
        return reservationDao.getReservationById(reservationId)
    }

    suspend fun deleteReservation(reservationId: Int) {
        reservationDao.deleteReservation(reservationId)
    }
}

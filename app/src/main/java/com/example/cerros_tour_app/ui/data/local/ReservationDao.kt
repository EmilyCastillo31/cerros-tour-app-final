package com.example.cerros_tour_app.ui.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface ReservationDao {

    @Insert
    suspend fun insertReservation(reservation: ReservationEntity)

    @Query("SELECT * FROM reservations WHERE userId = :userId ORDER BY createdAt DESC")
    fun getReservationsByUser(userId: String): Flow<List<ReservationEntity>>

    @Query("SELECT * FROM reservations WHERE id = :reservationId LIMIT 1")
    suspend fun getReservationById(reservationId: Int): ReservationEntity?

    @Query("DELETE FROM reservations WHERE id = :reservationId")
    suspend fun deleteReservation(reservationId: Int)

}

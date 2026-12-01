package com.example.cerros_tour_app.ui.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "reservations")
data class ReservationEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val userId: String,
    val tourId: Int,
    val tourName: String,
    val date: String,
    val time: String,
    val participants: Int,
    val pricePerPerson: Double,
    val totalPrice: Double,
    val status: String = "Confirmada",
    val createdAt: Long = System.currentTimeMillis()
)

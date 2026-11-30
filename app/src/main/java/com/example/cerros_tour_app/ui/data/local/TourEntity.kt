package com.example.cerros_tour_app.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tours")
data class TourEntity(
    @PrimaryKey
    val id: Int,

    val name: String,
    val description: String,
    val detailedDescription: String,
    val image: Int,
    val gallery: List<Int>,
    val pointsOfInterest: List<String>,
    val isFavorite: Boolean = false
)
package com.example.cerros_tour_app.ui.screens


data class ReservationForm(
    val tourId: Int,
    val tourName: String,
    val date: String,
    val time: String,
    val participants: Int,
    val pricePerPerson: Double
) {
    val totalPrice: Double
        get() = participants * pricePerPerson
}

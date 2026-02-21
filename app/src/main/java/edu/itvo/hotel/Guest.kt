package edu.itvo.hotel

data class Guest(
    val name: String,
    val dni: String,
    val reservationHistory: MutableList<Reservation> = mutableListOf()
)
package edu.itvo.hotel
import java.time.LocalDate
import java.time.temporal.ChronoUnit

data class Reservation(
    val room: Room,
    val guest: Guest,
    val checkIn: LocalDate,
    val checkOut: LocalDate
) {
    fun overlaps(start: LocalDate, end: LocalDate): Boolean {
        return !(end <= checkIn || start >= checkOut)
    }
    fun totalCost(): Double {
        val nights = ChronoUnit.DAYS.between(checkIn, checkOut)
        return nights * room.pricePerNight
    }
}
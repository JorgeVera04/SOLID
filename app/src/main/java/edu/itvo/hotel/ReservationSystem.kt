package edu.itvo.hotel
import java.time.LocalDate
class ReservationSystem(
    private val hotel: Hotel
) {
    fun createReservation(
        guest: Guest,
        room: Room,
        checkIn: LocalDate,
        checkOut: LocalDate
    ): Reservation {
        if (!checkIn.isBefore(checkOut)) {
            error("Invalid date range")
        }
        // Verificar disponibilidad por rango
        val existingReservations = hotel.getReservationsByRoom(room)
        if (existingReservations.any { it.overlaps(checkIn, checkOut) }) {
            error("Room ${room.number} is not available for selected dates")
        }
        val reservation = Reservation(room, guest, checkIn, checkOut)
        hotel.addReservation(reservation)
        guest.reservationHistory.add(reservation)
        return reservation
    }
    fun cancelReservation(reservation: Reservation) {
        hotel.removeReservation(reservation)
        reservation.guest.reservationHistory.remove(reservation)
    }
}
package edu.itvo.hotel

class Hotel {
    private val rooms = mutableListOf<Room>()
    private val reservations = mutableListOf<Reservation>()
    fun addRoom(room: Room) = rooms.add(room)
    fun addReservation(reservation: Reservation) = reservations.add(reservation)
    fun removeReservation(reservation: Reservation) = reservations.remove(reservation)
    fun getRooms(): List<Room> = rooms.toList()
    fun getReservations(): List<Reservation> = reservations.toList()
    fun getReservationsByRoom(room: Room): List<Reservation> =
        reservations.filter { it.room == room }
}
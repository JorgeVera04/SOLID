import edu.itvo.hotel.*
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test
import java.time.LocalDate

class ReservationSystemTest {
    private lateinit var hotel: Hotel
    private lateinit var system: ReservationSystem
    private lateinit var room: Room
    private lateinit var guest: Guest

    @Before
    fun setup() {
        hotel = Hotel()
        system = ReservationSystem(hotel)

        room = Room(
            number = 101,
            type = "Suite",
            pricePerNight = 200.0
        )

        guest = Guest(
            name = "Jorge",
            dni = "12345678"
        )

        hotel.addRoom(room)
    }

    @Test
    fun `guest can create reservation successfully`() {
        val reservation = system.createReservation(
            guest,
            room,
            LocalDate.of(2026, 3, 1),
            LocalDate.of(2026, 3, 5)
        )

        assertEquals(1, hotel.getReservations().size)
        assertTrue(guest.reservationHistory.contains(reservation))
    }

    @Test
    fun `cannot create overlapping reservation`() {
        system.createReservation(
            guest,
            room,
            LocalDate.of(2026, 3, 1),
            LocalDate.of(2026, 3, 5)
        )
        val exception = assertThrows(IllegalStateException::class.java) {
            system.createReservation(
                guest,
                room,
                LocalDate.of(2026, 3, 3),
                LocalDate.of(2026, 3, 7)
            )
        }
        assertTrue(exception.message!!.contains("not available"))
    }

    @Test
    fun `total cost is calculated correctly`() {
        val reservation = system.createReservation(
            guest,
            room,
            LocalDate.of(2026, 3, 1),
            LocalDate.of(2026, 3, 4)
        )

        val expectedCost = 3 * 200.0
        assertEquals(expectedCost, reservation.totalCost(), 0.01)
    }

    @Test
    fun `cancel reservation removes it from hotel and guest history`() {
        val reservation = system.createReservation(
            guest,
            room,
            LocalDate.of(2026, 3, 1),
            LocalDate.of(2026, 3, 5)
        )
        system.cancelReservation(reservation)
        assertTrue(hotel.getReservations().isEmpty())
        assertTrue(guest.reservationHistory.isEmpty())
    }

    @Test
    fun `room becomes available after cancellation`() {
        val reservation = system.createReservation(
            guest,
            room,
            LocalDate.of(2026, 3, 1),
            LocalDate.of(2026, 3, 5)
        )

        system.cancelReservation(reservation)

        val newReservation = system.createReservation(
            guest,
            room,
            LocalDate.of(2026, 3, 1),
            LocalDate.of(2026, 3, 5)
        )

        assertNotNull(newReservation)
        assertEquals(1, hotel.getReservations().size)
    }
}
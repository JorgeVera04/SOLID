import edu.itvo.events.*
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test
import java.time.LocalTime

class EventSystemTest {
    private lateinit var store: EventStore
    private lateinit var system: EventSystem
    private lateinit var activity1: Activity
    private lateinit var activity2: Activity
    private lateinit var overlappingActivity: Activity
    private lateinit var attendee: Attendee
    @Before
    fun setup() {
        store = EventStore()
        system = EventSystem(store)

        activity1 = Activity(
            name = "Kotlin Basics",
            speaker = "Ana",
            startTime = LocalTime.of(9, 0),
            endTime = LocalTime.of(10, 0),
            maxCapacity = 2
        )

        activity2 = Activity(
            name = "Clean Architecture",
            speaker = "Luis",
            startTime = LocalTime.of(10, 30),
            endTime = LocalTime.of(11, 30),
            maxCapacity = 2
        )

        overlappingActivity = Activity(
            name = "Advanced Kotlin",
            speaker = "Carlos",
            startTime = LocalTime.of(9, 30),
            endTime = LocalTime.of(10, 30),
            maxCapacity = 2
        )

        attendee = Attendee(
            name = "Jorge",
            email = "jorge@email.com"
        )
    }

    @Test
    fun `attendee can register successfully`() {
        system.register(attendee, activity1)

        assertEquals(1, store.getRegistrations().size)
        assertTrue(attendee.registeredActivities.contains(activity1))
    }

    @Test
    fun `cannot exceed activity capacity`() {
        val attendee2 = Attendee("Ana", "ana@email.com")
        val attendee3 = Attendee("Luis", "luis@email.com")

        system.register(attendee, activity1)
        system.register(attendee2, activity1)

        val exception = assertThrows(IllegalStateException::class.java) {
            system.register(attendee3, activity1)
        }
        assertTrue(exception.message!!.contains("full"))
    }

    @Test
    fun `cannot register overlapping activities`() {
        system.register(attendee, activity1)

        val exception = assertThrows(IllegalStateException::class.java) {
            system.register(attendee, overlappingActivity)
        }

        assertTrue(exception.message!!.contains("overlaps"))
    }

    @Test
    fun `can register non overlapping activities`() {
        system.register(attendee, activity1)
        system.register(attendee, activity2)

        assertEquals(2, attendee.registeredActivities.size)
    }

    @Test
    fun `show registrations by attendee`() {
        system.register(attendee, activity1)

        val registrations =
            store.getRegistrationsByAttendee(attendee)

        assertEquals(1, registrations.size)
        assertEquals(activity1, registrations.first().activity)
    }

    @Test
    fun `show registrations by activity`() {
        system.register(attendee, activity1)

        val registrations =
            store.getRegistrationsByActivity(activity1)

        assertEquals(1, registrations.size)
        assertEquals(attendee, registrations.first().attendee)
    }
}
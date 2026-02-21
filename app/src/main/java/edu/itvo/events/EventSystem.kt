package edu.itvo.events

class EventSystem(
    private val store: EventStore
) {
    fun register(attendee: Attendee, activity: Activity) {
        // Validar cupo
        val currentCount =
            store.getRegistrationsByActivity(activity).size
        if (currentCount >= activity.maxCapacity) {
            error("Activity ${activity.name} is full")
        }
        // Validar solapamiento
        val attendeeActivities =
            store.getRegistrationsByAttendee(attendee)
                .map { it.activity }
        if (attendeeActivities.any { overlaps(it, activity) }) {
            error("Activity time overlaps for attendee ${attendee.name}")
        }
        val registration = EventRegistration(attendee, activity)
        store.addRegistration(registration)
        attendee.registeredActivities.add(activity)
    }
    private fun overlaps(a1: Activity, a2: Activity): Boolean {
        return !(a2.endTime <= a1.startTime ||
                a2.startTime >= a1.endTime)
    }
}
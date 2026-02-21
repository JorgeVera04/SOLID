package edu.itvo.events

class EventStore {
    private val registrations = mutableListOf<EventRegistration>()
    fun addRegistration(registration: EventRegistration) =
        registrations.add(registration)
    fun removeRegistration(registration: EventRegistration) =
        registrations.remove(registration)
    fun getRegistrations(): List<EventRegistration> =
        registrations.toList()
    fun getRegistrationsByActivity(activity: Activity): List<EventRegistration> =
        registrations.filter { it.activity == activity }
    fun getRegistrationsByAttendee(attendee: Attendee): List<EventRegistration> =
        registrations.filter { it.attendee == attendee }
}
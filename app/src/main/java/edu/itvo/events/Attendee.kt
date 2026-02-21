package edu.itvo.events

data class Attendee(
    val name: String,
    val email: String,
    val registeredActivities: MutableList<Activity> = mutableListOf()
)
package edu.itvo.events

import java.time.LocalTime

data class Activity(
    val name: String,
    val speaker: String,
    val startTime: LocalTime,
    val endTime: LocalTime,
    val maxCapacity: Int
)
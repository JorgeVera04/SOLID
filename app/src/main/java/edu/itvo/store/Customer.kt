package edu.itvo.store
data class Customer(
    val name: String,
    val email: String,
    val orderHistory: MutableList<Order> = mutableListOf()
)
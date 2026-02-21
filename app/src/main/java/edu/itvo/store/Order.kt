package edu.itvo.store
import java.time.LocalDate

data class Order(
    val customer: Customer,
    val products: List<Product>,
    val date: LocalDate,
    val total: Double
)
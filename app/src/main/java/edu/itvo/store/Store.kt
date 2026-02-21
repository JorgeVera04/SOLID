package edu.itvo.store

class Store {
    private val products = mutableListOf<Product>()
    private val customers = mutableListOf<Customer>()
    private val orders = mutableListOf<Order>()
    fun addProduct(product: Product) = products.add(product)
    fun addCustomer(customer: Customer) = customers.add(customer)
    fun addOrder(order: Order) = orders.add(order)
    fun getProducts(): List<Product> = products.toList()
    fun getCustomers(): List<Customer> = customers.toList()
    fun getOrders(): List<Order> = orders.toList()
}
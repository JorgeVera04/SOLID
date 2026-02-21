package edu.itvo.store

class Cart {
    private val products = mutableListOf<Product>()
    fun addProduct(product: Product) {
        products.add(product)
    }
    fun getProducts(): List<Product> = products.toList()
    fun clear() {
        products.clear()
    }
}
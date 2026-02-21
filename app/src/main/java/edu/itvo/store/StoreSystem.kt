package edu.itvo.store
import java.time.LocalDate

class StoreSystem(
    private val store: Store
) {
    private val TAX_RATE = 0.16 // 16% IVA
    fun checkout(customer: Customer, cart: Cart) {
        val products = cart.getProducts()
        if (products.isEmpty()) {
            error("Cart is empty")
        }
        // Verificar stock
        products.forEach { product ->
            if (product.stock <= 0) {
                error("Product ${product.name} is out of stock")
            }
        }
        // Calcular subtotal
        val subtotal = products.sumOf { it.price }
        // Aplicar impuestos
        val total = subtotal + (subtotal * TAX_RATE)
        // Descontar stock
        products.forEach { product ->
            product.stock -= 1
        }
        // Crear orden
        val order = Order(
            customer = customer,
            products = products,
            date = LocalDate.now(),
            total = total
        )
        // Registrar en tienda
        store.addOrder(order)
        // Registrar en historial del cliente
        customer.orderHistory.add(order)
        // Vaciar carrito
        cart.clear()
    }
}
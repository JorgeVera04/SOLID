import edu.itvo.store.*
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test

class StoreSystemTest {
    private lateinit var store: Store
    private lateinit var system: StoreSystem
    private lateinit var customer: Customer
    private lateinit var product1: Product
    private lateinit var product2: Product
    private lateinit var cart: Cart
    @Before
    fun setup() {
        store = Store()
        system = StoreSystem(store)
        customer = Customer(
            name = "Jorge",
            email = "jorge@email.com"
        )
        product1 = Product("Laptop", 1000.0, 5)
        product2 = Product("Mouse", 100.0, 3)
        cart = Cart()
        store.addCustomer(customer)
        store.addProduct(product1)
        store.addProduct(product2)
    }

    @Test
    fun `customer can checkout successfully`() {
        cart.addProduct(product1)
        cart.addProduct(product2)

        system.checkout(customer, cart)

        assertEquals(1, store.getOrders().size)
        assertEquals(1, customer.orderHistory.size)
    }

    @Test
    fun `cannot checkout if product is out of stock`() {
        val outProduct = Product("Keyboard", 50.0, 0)
        store.addProduct(outProduct)

        cart.addProduct(outProduct)

        val exception = assertThrows(IllegalStateException::class.java) {
            system.checkout(customer, cart)
        }

        assertTrue(exception.message!!.contains("out of stock"))
    }

    @Test
    fun `total includes tax`() {
        cart.addProduct(product1) // 1000

        system.checkout(customer, cart)

        val order = customer.orderHistory.first()

        val expectedTotal = 1000.0 + (1000.0 * 0.16)

        assertEquals(expectedTotal, order.total, 0.01)
    }

    @Test
    fun `stock decreases after checkout`() {
        cart.addProduct(product1)

        system.checkout(customer, cart)

        assertEquals(4, product1.stock)
    }

    @Test
    fun `cart is cleared after checkout`() {
        cart.addProduct(product1)

        system.checkout(customer, cart)

        assertTrue(cart.getProducts().isEmpty())
    }
}
/* The outside world (main) can only interact with the Shop facade.
 * It cannot see the internal product list, nor call subsystem classes. */
fun main() {

    val shop = Shop()

    // Allowed: interaction through facade methods only
    shop.addProduct(Product("SKU-001", "Notebook", 2.50, 10))
    shop.addProduct(Product("SKU-002", "Pen", 1.20, 20))

    // Search through facade
    val p = shop.searchForProduct("SKU-002")
    println("Search result: $p")

    // Sell through facade (coordinates multiple subsystems safely)
    shop.sellProduct("SKU-002", 3, "CARD")

    // Demonstrate failure paths are also controlled by facade logic
    shop.sellProduct("SKU-002", 100, "CARD")   // insufficient stock
    shop.sellProduct("SKU-001", 1, "BITCOIN")  // unsupported payment method
}

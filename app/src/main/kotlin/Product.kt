// Data object representing a product in the shop domain.
// This is a simple entity; it does not expose system internals.
data class Product(
    val sku: String,
    val name: String,
    val unitPrice: Double,
    var quantity: Int
)

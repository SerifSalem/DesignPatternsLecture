// Shop is a FACADE.
/* The outside world (e.g., main()) interacts ONLY with this class.
 * Internal subsystems (inventory, pricing, payment, receipt printing)
 * are hidden to prevent unintended manipulation and to make the system robust.*/

class Shop {
    // Internals are hidden: the outside world cannot see or modify these directly.
    private val inventory = Inventory()
    private val pricingService = PricingService()
    private val paymentService = PaymentService()
    private val receiptPrinter = ReceiptPrinter()

    // Facade method 1: addProduct()
    // The outside world can add stock, but cannot directly edit the internal list.
    fun addProduct(product: Product) {
        inventory.add(product)
    }

    // Facade method 2: searchForProduct()
    // The outside world requests a lookup through a safe facade operation.
    fun searchForProduct(sku: String): Product? {
        return inventory.findBySku(sku)
    }

    // Facade method 3: sellProduct()
    // This is intentionally the only supported way to perform a sale.
    /* Internally, selling requires coordination between subsystems:
     * validate stock; compute total price; take payment; reduce stock; print receipt
     */
    fun sellProduct(sku: String, quantity: Int, paymentMethod: String): Boolean {
        val product = inventory.findBySku(sku)
            ?: run {
                println("Sale failed: no product found with SKU=$sku")
                return false
            }

        if (!inventory.hasSufficientStock(sku, quantity)) {
            println("Sale failed: insufficient stock for ${product.name}")
            return false
        }

        val total = pricingService.calculateTotal(product.unitPrice, quantity)

        val paid = paymentService.takePayment(total, paymentMethod)
        if (!paid) {
            println("Sale failed: payment rejected")
            return false
        }

        inventory.reduceStock(sku, quantity)
        receiptPrinter.printReceipt(product, quantity, total, paymentMethod)

        return true
    }

    // ------------Internal subsystem classes-------------

    // Inventory is an internal subsystem.
    private class Inventory {
        private val products = mutableListOf<Product>()

        fun add(product: Product) {
            // If SKU already exists, merge quantities instead of duplicating entries.
            val existing = products.find { it.sku == product.sku }
            if (existing == null) {
                products.add(product)
            } else {
                existing.quantity += product.quantity
            }
        }

        fun findBySku(sku: String): Product? {
            return products.find { it.sku == sku }
        }

        fun hasSufficientStock(sku: String, quantity: Int): Boolean {
            val p = findBySku(sku) ?: return false
            return p.quantity >= quantity
        }

        fun reduceStock(sku: String, quantity: Int) {
            val p = findBySku(sku) ?: return
            p.quantity -= quantity
        }
    }

    // PricingService is an internal subsystem.
    private class PricingService {
        fun calculateTotal(unitPrice: Double, quantity: Int): Double {
            return unitPrice * quantity
        }
    }

    //PaymentService is an internal subsystem.
    private class PaymentService {
        fun takePayment(amount: Double, method: String): Boolean {
            // Simplified: accept "CARD" and "CASH" only.
            return when (method.uppercase()) {
                "CARD", "CASH" -> {
                    println("Payment accepted: £$amount via $method")
                    true
                }
                else -> {
                    println("Payment method not supported: $method")
                    false
                }
            }
        }
    }

    // ReceiptPrinter is an internal subsystem.
    private class ReceiptPrinter {
        fun printReceipt(product: Product, quantity: Int, total: Double, method: String) {
            println("----- RECEIPT -----")
            println("Item: ${product.name} (${product.sku})")
            println("Qty : $quantity")
            println("Total: £$total")
            println("Paid via: $method")
            println("-------------------")
        }
    }
}

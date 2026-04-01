open class Product(
    private val name: String,
    private val price: Double
) {
    fun getName(): String = name
    fun getPrice(): Double = price

    override fun toString(): String = "$name ($${"%.2f".format(price)})"
}
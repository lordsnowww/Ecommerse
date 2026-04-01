class PhysicalProduct(
    name: String,
    price: Double,
    private val weight: Double
) : Product(name, price), Shippable {

    fun getWeight(): Double = weight

    override fun getShippingCost(): Double = weight * 2.0

    override fun toString(): String =
        "${super.toString()} | Weight: ${weight}kg | Shipping: $${"%.2f".format(getShippingCost())}"
}
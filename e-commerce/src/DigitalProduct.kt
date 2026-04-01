class DigitalProduct(
    name: String,
    price: Double
) : Product(name, price) {

    override fun toString(): String = "${super.toString()} | Digital (no shipping)"
}
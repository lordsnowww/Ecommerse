abstract class Category(
    private val name: String,
    private val products: MutableList<Product> = mutableListOf()
) {
    fun getName(): String = name

    fun addProduct(product: Product) {
        products.add(product)
    }

    fun getProducts(): List<Product> = products.toList()

    abstract fun describe(): String
}
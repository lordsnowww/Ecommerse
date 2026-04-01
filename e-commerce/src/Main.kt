fun main() {
    val electronics = ElectronicsCategory()
    val clothing = ClothingCategory()
    val homeGoods = HomeGoodsCategory()
    val categories = listOf(electronics, clothing, homeGoods)

    while (true) {
        println("\n=============================")
        println("       ECOMMERCE MENYU")
        println("=============================")
        println("1. Fiziki məhsul əlavə et")
        println("2. Rəqəmsal məhsul əlavə et")
        println("3. Bütün məhsulları göstər")
        println("4. Shipping xərclərini göstər")
        println("5. Çıxış")
        print("Seçiminizi daxil edin: ")

        when (readLine()?.trim()) {
            "1" -> addPhysicalProduct(categories)
            "2" -> addDigitalProduct(categories)
            "3" -> showAllProducts(categories)
            "4" -> showShipping(categories)
            "5" -> {
                println("Proqramdan çıxılır...")
                return
            }
            else -> println("Yanlış seçim! Yenidən cəhd edin.")
        }
    }
}

fun chooseCategory(categories: List<Category>): Category? {
    println("\nKateqoriya seçin:")
    categories.forEachIndexed { index, cat ->
        println("${index + 1}. ${cat.getName()}")
    }
    print("Seçim: ")
    val input = readLine()?.trim()?.toIntOrNull()
    return if (input != null && input in 1..categories.size) {
        categories[input - 1]
    } else {
        println("Yanlış seçim!")
        null
    }
}

fun addPhysicalProduct(categories: List<Category>) {
    val category = chooseCategory(categories) ?: return

    print("Məhsulun adı: ")
    val name = readLine()?.trim() ?: return

    print("Qiyməti (məs: 49.99): ")
    val price = readLine()?.trim()?.toDoubleOrNull()
    if (price == null) { println("Yanlış qiymət!"); return }

    print("Çəkisi kg ilə (məs: 1.5): ")
    val weight = readLine()?.trim()?.toDoubleOrNull()
    if (weight == null) { println("Yanlış çəki!"); return }

    category.addProduct(PhysicalProduct(name, price, weight))
    println("✅ '$name' ${category.getName()} kateqoriyasına əlavə edildi.")
}

fun addDigitalProduct(categories: List<Category>) {
    val category = chooseCategory(categories) ?: return

    print("Məhsulun adı: ")
    val name = readLine()?.trim() ?: return

    print("Qiyməti (məs: 9.99): ")
    val price = readLine()?.trim()?.toDoubleOrNull()
    if (price == null) { println("Yanlış qiymət!"); return }

    category.addProduct(DigitalProduct(name, price))
    println("✅ '$name' ${category.getName()} kateqoriyasına əlavə edildi.")
}

fun showAllProducts(categories: List<Category>) {
    println("\n=== BÜTÜN MƏHSULLAR ===")
    var total = 0
    for (category in categories) {
        val products = category.getProducts()
        if (products.isEmpty()) continue
        println("\n📦 ${category.getName()}:")
        for (product in products) {
            total++
            when (product) {
                is PhysicalProduct -> println("  [Fiziki]    $product")
                is DigitalProduct  -> println("  [Rəqəmsal] $product")
            }
        }
    }
    if (total == 0) println("Heç bir məhsul yoxdur.")
}

fun showShipping(categories: List<Category>) {
    println("\n=== SHİPPİNG XƏRCLƏRİ ===")
    var totalCost = 0.0
    var found = false
    for (category in categories) {
        for (product in category.getProducts()) {
            if (product is Shippable) {
                val cost = product.getShippingCost()
                totalCost += cost
                found = true
                println("  ${product.getName()} → $${"%.2f".format(cost)}")
            }
        }
    }
    if (!found) {
        println("Göndərilə bilən məhsul yoxdur.")
    } else {
        println("  ─────────────────────")
        println("  Ümumi shipping: $${"%.2f".format(totalCost)}")
    }
}
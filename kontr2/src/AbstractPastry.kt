import interfaces.BakeryProduct

abstract class AbstractPastry : BakeryProduct {
    abstract val name: String
    abstract val dough: String
    abstract val cream: String
    abstract val weight: Double
    abstract val calories: Int
    abstract val price: Double

    override fun displayInfo() {
        println("===================")
        println("Пирожное: $name")
        println("Тесто: $dough")
        println("Крем: $cream")
        println("Вес: $weight г")
        println("Калорийность: $calories")
        println("Цена: $price руб")
        println("===================")
    }
    override fun getDescription(): String {
        return "$name ($dough, $cream) - ${weight}г, ${price}руб"
    }
}
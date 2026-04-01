import kotlinx.coroutines.delay

class Pastry(
    override val name: String,
    override val dough: String,
    override val cream: String,
    override val weight: Double,
    override val calories: Int,
    override val price: Double
) : AbstractPastry() {

    suspend fun processWithDelay() {
        println("Обрабатываю пирожное \"$name\"...")
        delay(2000)
        println("Обработка завершена!")
    }
    suspend fun showWithDelay(delayMs: Long) {
        delay(delayMs)
        println("Сопрограмма: ${getDescription()}")
    }
}
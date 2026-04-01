import kotlinx.coroutines.*
import java.util.Scanner

suspend fun main() {
    val scanner = Scanner(System.`in`)
    val pastries = mutableListOf<Pastry>()
    println("ПРОГРАММА УЧЕТА ПИРОЖНЫХ")
    println("Введите данные для 3 пирожных:")
    for (i in 1..3) {
        println("Пирожное $i")
        print("Название: ")
        val name = scanner.nextLine()
        print("Тип теста: ")
        val dough = scanner.nextLine()
        print("Тип крема: ")
        val cream = scanner.nextLine()
        print("Вес (г): ")
        val weight = scanner.nextLine().toDouble()
        print("Калорийность (ккал/100г): ")
        val calories = scanner.nextLine().toInt()
        print("Цена (руб): ")
        val price = scanner.nextLine().toDouble()
        val pastry = Pastry(name, dough, cream, weight, calories, price)
        pastries.add(pastry)
        println()
    }
    println("ВСЕ ПИРОЖНЫЕ")
    for (pastry in pastries) {
        pastry.displayInfo()
    }
    print("Сколько раз запустить функцию в сопрограмме?")
    val n = scanner.nextLine().toInt()
    println("1-я ФУНКЦИЯ (с задержкой 2 сек)")
    runBlocking {
        pastries[0].processWithDelay()
    }
    println("2-я ФУНКЦИЯ (сопрограммы)")
    runBlocking {
        for (i in 0 until n) {
            val index = i % pastries.size
            launch {
                pastries[index].showWithDelay(i * 1000L)
            }
        }
        delay(n * 1000L + 1000)
    }
}
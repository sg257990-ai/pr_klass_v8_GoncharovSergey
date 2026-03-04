fun main() {
    println("--Информация о птице--")
    println("Введите вид птицы: ")
    val species = readln()!!. toString()
    println("Введите цвет птицы: ")
    val color = readln()!!.toString()
    println("Введите возраст птицы: ")
    val age = readln()!!.toInt()
    val bird = Bird(species, color, age)


}
class Bird (val color: String, val age: Int, val species: String) {
    fun fly() {
        println("$species ($color) летит")
    }

    fun info() {
        println("--Информация о птице--")
        println("Вид: $species")
        println("Окрас: $color")
        println("Возраст: $age")
    }
    fun age(bird: Bird) {
        when {
            bird.age < 1 -> println("Птенец")
            bird.age < 3 -> println("молодая птица")
            bird.age < 7 -> println("Взрослая птица")
            else -> println("Пожилая птица")
        }
    }

    fun birtday() {
        age++
        println("Года прибавлены к возрасту $species. Теперь возраст: $age лет")
    }

    fun createdBird (number: Int): Bird {
     println("Введите вид птицы: ")
    val species = readln()!!. toString()
    println("Введите цвет птицы: ")
    val color = readln()!!.toString()
    println("Введите возраст птицы: ")
    val age = readln()!!.toInt()
        return Bird(species, color, age)
    }


}







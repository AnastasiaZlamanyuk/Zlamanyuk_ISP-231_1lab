fun main() {
    //1
    val game = "Sims 4 "
    val number = 2
    val pi = 3.14
    val byk = 'A'
    println("Любимая игра: $game")
    println("Любимая цифра $number")
    println("Значение числа пи $pi")
    println("Любимая буква $byk")
    println()
    //2
    val a = 5
    var b = 6
    println("$a and $b")
    println()
    //3
    val pi1 = 3.14
    val radius = 5
    println("Площадь круга: ${pi1 * radius * radius}")
    println()
    //4
    print("Введите ваше имя: ")
    val name = readln()
    print("Введите год вашего рождения: ")
    var age = readln().toInt()
    println("$name, вам ${2025 - age} лет")
    println()
    //5
    print("Введите первое число: ")
    var a1 = readln().toInt()
    print("Введите второе число: ")
    var b1 = readln().toInt()
    println("$a1 + $b1 = ${a1 + b1}")
    println("$a1 - $b1 = ${a1 - b1}")
    println("$a1 * $b1 = ${a1 * b1}")
    println()
    //6
    print("Введите трехзначное число: ")
    var l = readln().toInt()
    val c1 = l / 100
    val c2 = l / 10 % 10
    val c3 = l % 10
    println("Сумма цифр: $c1 + $c2 + $c3 = ${c1 + c2 + c3}")
    println()
    //7
    print("Введите строку-разделитель: ")
    val raz = readln()
    print("Введите строку 1: ")
    val d1 = readln()
    print("Введите строку 2: ")
    val d2 = readln()
    print("Введите строку 3: ")
    val d3 = readln()
    println("$d1$raz$d2$raz$d3")
    println()
    //8
    print("Введите число: ")
    var chis = readln().toInt()
    println(chis)
    println(chis + 1)
    println(chis + 2)
    println()
    //9
    print("Введите число: ")
    var o = readln().toInt()
    val g1 = o / 100
    val g2 = o / 10 % 10
    val g3 = o % 10
    println("$g3$g2$g1")
    println()
    //10
    print("Введите число: ")
    var t = readln().toInt()
    val t1 = (t / 100) % 10
    println("Число сотен: $t1")
}
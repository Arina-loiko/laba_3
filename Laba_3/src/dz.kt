import kotlin.random.Random
fun main() {
    //1
//    val target = Random.nextInt(1, 50)
//    println("Угадай число от 1 до 50")
//    while (true) {
//        print("Введите число: ")
//        val input = readln().toInt()
//        when {
//            input < target -> println("Загаданное число больше.")
//            input > target -> println("Загаданное число меньше.")
//            else -> {
//                println("Поздравляю! Ты угадал число: $target")
//                break
//            }
//
//        }
//    }



    //2
//    print("введите текст ")
//    var Tekst: String? = readln()
//    var c = 0
//    if (Tekst != null) {
//        for (i in Tekst) if (i == 'a' || i == 'e' || i == 'i' || i == 'o' || i == 'u') {
//            c++
//
//        }
//    }
//    println(c)




    //3
//    print("введите число: ")
//    var n = readln().toInt()
//    while (n >= 1) {
//        println(n)
//        n--
//    }



    //4
//    val st = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz"
//    val intt = "0123456789"
//    val s = "!@#$%^&*"
//    val a = st + intt + s
//    val lenn = (8..16).random()
//    var pas = ""
//
//    pas += st.random()
//    pas += intt.random()
//    pas += s.random()
//
//    for (i in 3 until lenn) {
//        pas += a.random()
//    }
//    println("Пароль: $pas")




    //5
//    print("Введите имя: ")
//    var name = readln().toString()
//    println("первый вопрос: какой ваш любимый цвет?")
//    var answer1 = readln().toString()
//    println("второй вопрос: любите ли вы пельмени?")
//    var answer2 = readln().toString()
//    println("трерий вопрос: назовите номер карты и три цифры на обратной стороне.")
//    var answer3 = readln().toString()
//    val f = listOf(
//        "Ты крутой!",
//        "Хорошая работа!",
//        "Отличные ответы!",
//        "Молодец!",
//        "Прекрасно!",
//        "Замечательно!",
//        "Великолепно!",
//        "Так держать!"
//    )
//    println("Результаты опроса")
//    println("Имя: $name")
//    println("Ответ 1: $answer1")
//    println("Ответ 2: $answer2")
//    println("Ответ 3: $answer3")
//    println(f.random())




    //6
//    print("введите число: ")
//    val n = readln().toInt()
//    var sum = 0
//    var i = 1
//    while (i <= n) {
//        sum += i
//        i++
//    }
//    println("Сумма = $sum")



    //7
//    for (i in 1..10) {
//        val d = (1..6).random()
//        println("Бросок $i: $d")
//    }



      //8
//    val num1 = (0..5).random()
//    val num2 = (0..5).random()
//    val num3 = (0..5).random()
//
//    println("Числа: $num1, $num2, $num3")
//
//    if (num1 == num2 && num2 == num3) {
//        println("ДЖЕЕКПОООООООТ!")
//    }else{
//        println("к сожелению, вы проиграли!")
//    }



    //9
//    var balance = (100..1000).random()
//    println("Начальный баланс: $balance рублей")
//
//    var day = 1
//    while (balance > 0) {
//        val w = (10..100).random()
//        val snali = if (w > balance) balance else w
//
//        balance -= snali
//        println("День $day: сняли $snali рублей, осталось: $balance рублей")
//        day++
//    }
//
//    println("Деньги закончились!")


    //10
//    val day = listOf("Пн", "Вт", "Ср", "Чт", "Пт", "Сб", "Вс")
//    val temp = List(7) { (-10..30).random() }
//
//    println("Температура за неделю:")
//    for (i in day.indices) {
//        println("${day[i]}: ${temp[i]}°C")
//    }
//
//    println("\nДни с отрицательной температурой:")
//    for (i in day.indices) {
//        if (temp[i] < 0) {
//            println("${day[i]}: ${temp[i]}°C")
//        }
//    }
}
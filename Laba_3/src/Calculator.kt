fun main(){
    print("Введите первое число , знак операции и второе число через пробел: ")
    val input = readln().split(" ")
    val symbols = input[1]
    val firstNumber = input[0].toDouble()
    val secondNumber: Double = input[2].toDouble()
    var result = 0.0
    when (symbols){
        "/" -> result = firstNumber / secondNumber
        "*" -> result = firstNumber * secondNumber
        "+" -> result = firstNumber + secondNumber
        "-" -> result = firstNumber - secondNumber
        else -> println("Некорректный ввод")
    }
    println("$firstNumber $symbols $secondNumber = $result")
}
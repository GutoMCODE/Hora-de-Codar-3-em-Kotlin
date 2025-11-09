fun main() {
    println("Digite o primeiro número: ")
    val num1 = readln()!!.toInt()

    println("Digite o segundo número (maior que o primeiro).")
    val num2 = readln()!!.toInt()

    var soma = 0

    var contador = 0

    for (i in num1..num2) {
        soma += i
        contador++
    }

    val media = soma.toDouble() / contador

    println("A média aritmética dos números entre $num1 e $num2 é: $media!")



}
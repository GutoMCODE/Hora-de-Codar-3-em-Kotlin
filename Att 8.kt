fun main() {
    print("Digite um valor N (maior que zero: ")
    val n = readLine()!!.toInt()

    if (n > 0) {
        for (i in 1..n) {
            println(i)
        }
    } else {
        println("O valor de N deve ser maior que zero.")
    }
}
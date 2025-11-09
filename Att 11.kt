fun main() {
    print("Digite um valor: ")
    val n = readln()!!.toInt()

    println("Tabuadas do 1 até $n ")

    for (i in 1..n) {
        println("Tabuada do $i:")
        for (j in 1..10) {
            println("$i x $j = ${i * j}")
        }
        println()
    }
}
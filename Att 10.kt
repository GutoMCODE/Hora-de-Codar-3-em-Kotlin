fun main() {
    var dentroIntervalo = 0
    var foraIntervalo = 0

    for (i in 1..10) {
        println("Digite o ${i} valor : ")
        val valor = readLine()!!.toInt()

        if (valor in 24..42) {
            dentroIntervalo++
        } else {
            foraIntervalo++
        }
    }
    println("Quantidade de valores entre 24 e 42: $dentroIntervalo")
    println("Quantidade de valores fora do intervalo: $foraIntervalo")
}
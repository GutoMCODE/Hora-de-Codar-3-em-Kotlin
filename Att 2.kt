fun main() {
    print("Digite o primeiro valor: ")
    val valor1 = readln()!!.toDouble()
    var valor2: Double

    do {
        print("Digite o segundo valor (maior que zero): ")
        valor2 = readln()!!.toDouble()

        if (valor2 <= 0) {
            println("Valor inválido! O segundo valor deve ser maior que zero.")
        }
    } while (valor2 <= 0)

    val resultado = valor1 / valor2

    println("O resultado da divisão: é $resultado")
}
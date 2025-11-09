fun main() {
    var soma = 0.0
    val totalNotas = 6

    for (i in 1..totalNotas) {
        var nota: Double

        do {
            print("Digite a nota $i (0 a 10): ")
            nota = readLine()!!.toDouble()

            if (nota < 0 || nota > 10) {
                println("Valor inválido! A nota deve estar entre 0 e 10.")
            }
        }while (nota < 0  || nota > 10)

        soma += nota
    }

    val media = soma / totalNotas

    println("\n A média simples do aluno é: $media!")
}
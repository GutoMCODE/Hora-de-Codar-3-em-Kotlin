fun main() {
    var aprovados = 0
    var resposta = String()

    do {
        print("Digite a primeira nota: ")
        val nota1 = readln()!!.toDouble()

        print("Digite a segunda nota: ")
        val nota2 = readln()!!.toDouble()

        val media = (nota1 + nota2) / 2

        println("A média final é: $media!")

        if (media >= 9.5) {
            println("Aluno aprovado!")
            aprovados++
        } else {
            println("Aluno reprovado")
        }
        println("\nCalcular a média de outro aluno? (Sim ou não)?")
        resposta = readln()!!.trim().uppercase()

    }while (resposta == "Sim")

    println ("Quantidade de alunos aprovados: $aprovados")
}
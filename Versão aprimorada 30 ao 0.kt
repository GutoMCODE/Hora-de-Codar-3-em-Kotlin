fun main() {
    val tempoTotal = 30

    for (tempo in tempoTotal downTo 0) {
        val porcentagem = ((tempo.toDouble() / tempoTotal) * 100).toInt()
        val barra = buildBar(porcentagem)

        print("BOMBA ARMADA! CONTAGEM REGRESSIVA")
        println("[$barra] $porcentagem% restante: ")
        println("Tempo restante: $tempo segundos")

        Thread.sleep(1000)
    }
    println("EXPLOSÃO")
}

fun buildBar(porcentagem: Int): String {
    val totalBlocos = 30
    val blocosRestantes = (porcentagem * totalBlocos) / 100
    val barra = "█".repeat(blocosRestantes) + "-".repeat(totalBlocos - blocosRestantes)
    return barra
}



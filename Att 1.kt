fun main() {
    // contagem regressiva 30 - 0

    for (tempo in 30 downTo 0) {
        println("Tempo restante: $tempo segundos")
        Thread.sleep(1000) // Pausa de 1 segundo entre numeros (1000 = 1 segundo)
    }
    println("EXPLOSÃO!")
}
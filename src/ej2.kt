class Semaforo {
    // Atributo con un estado inicial
    var color: String = "rojo"

    // Métodos que cambian el estado
    fun cambiarRojo() {
        color = "rojo"
    }

    fun cambiarAmarillo() {
        color = "amarillo"
    }

    fun cambiarVerde() {
        color = "verde"
    }

    // Método que devuelve el estado actual
    fun mostrarColor(): String {
        return color
    }
}

fun main() {
    val semaforo = Semaforo()

    semaforo.cambiarVerde()
    println(semaforo.mostrarColor()) // verde
}
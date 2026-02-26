class Puerta {
    var abierta: Boolean = false

    // Métodos para cambiar el estado
    fun abrir() {
        abierta = true
    }

    fun cerrar() {
        abierta = false
    }

    // Método que evalúa el estado y devuelve un texto
    fun estado(): String {
        return if (abierta) {
            "Abierta"
        } else {
            "Cerrada"
        }
    }
}

fun main() {
    val puerta = Puerta()

    puerta.abrir()

    println(puerta.estado()) // Abierta
}
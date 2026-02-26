class Lampara {
    // Atributo
    var encendida: Boolean = false

    // Métodos
    fun encender() {
        encendida = true
    }

    fun apagar() {
        encendida = false
    }

    fun estado(): String {
        return if (encendida) {
            "Encendida"
        } else {
            "Apagada"
        }
    }
}

fun main() {
    val lampara = Lampara()
    println(lampara.estado()) // Apagada

    lampara.encender()
    println(lampara.estado()) // Encendida
}
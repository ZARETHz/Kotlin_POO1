class Reproductor {
    // Atributos con valores por defecto
    var cancion: String = ""
    var reproduciendo: Boolean = false

    // Métodos
    fun reproducir(nuevaCancion: String) {
        cancion = nuevaCancion
        reproduciendo = true
    }

    fun pausar() {
        reproduciendo = false
    }

    fun estado(): String {
        return if (reproduciendo) {
            "Reproduciendo $cancion"
        } else {
            "Pausado"
        }
    }
}

fun main() {
    val rep = Reproductor()

    rep.reproducir("Imagine")
    println(rep.estado()) // Reproduciendo Imagine

    rep.pausar()
    println(rep.estado()) // Pausado
}
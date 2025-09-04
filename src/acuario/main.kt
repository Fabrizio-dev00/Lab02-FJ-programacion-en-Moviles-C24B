package Acuario

fun construirAcuario() {
    // acuario rectangular
    val miAcuario = Acuario(largo = 25, ancho = 25, alto = 40)
    miAcuario.imprimirTamano()

    // tanque cilíndrico
    val miTorre = TanqueTorre(alto = 45, diametro = 25)
    miTorre.imprimirTamano()
}

fun main() {
    construirAcuario()
}

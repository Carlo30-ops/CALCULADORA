
// Archivo: EjerciciosKotlin.kt
// Descripción: Solución a los 9 ejercicios propuestos de la guía de Kotlin

fun main() {
    println("===== EJERCICIO 1: SUMA =====")
    ejercicio1()

    println("\n===== EJERCICIO 2: RESTA =====")
    ejercicio2()

    println("\n===== EJERCICIO 3: MULTIPLICACIÓN =====")
    ejercicio3()

    println("\n===== EJERCICIO 4: PAR O IMPAR =====")
    ejercicio4()
D
    println("\n===== EJERCICIO 5: LISTA DE PAÍSES Y CAPITALES =====")
    ejercicio5()

    println("\n===== EJERCICIO 6: CONCATENAR NOMBRE Y EDAD =====")
    ejercicio6()

    println("\n===== EJERCICIO 7: CLASIFICAR NÚMERO =====")
    ejercicio7()

    println("\n===== EJERCICIO 8: COMPARAR DOS NÚMEROS =====")
    ejercicio8()

    println("\n===== EJERCICIO 9: LISTA MULTIPLICADA POR 2 =====")
    ejercicio9()
}

// Ejercicio 1: Suma de tres números con métodos
fun ejercicio1() {
    val a = 5
    val b = 8
    val c = 12
    val resultado = a.plus(b).plus(c)
    println("La suma de $a + $b + $c es: $resultado")
}

// Ejercicio 2: Resta de dos números
fun ejercicio2() {
    val a = 15
    val b = 7
    val resultado = a.minus(b)
    println("La resta de $a - $b es: $resultado")
}

// Ejercicio 3: Multiplicación de dos números
fun ejercicio3() {
    val a = 6
    val b = 9
    val resultado = a.times(b)
    println("La multiplicación de $a * $b es: $resultado")
}

// Ejercicio 4: Verificar número par o impar
fun ejercicio4() {
    val numero = 11
    if (numero % 2 == 0) {
        println("$numero es par")
    } else {
        println("$numero es impar")
    }
}

// Ejercicio 5: Lista de países y capitales
fun ejercicio5() {
    val paises = mapOf(
        "Colombia" to "Bogotá",
        "Argentina" to "Buenos Aires",
        "México" to "Ciudad de México",
        "España" to "Madrid",
        "Japón" to "Tokio"
    )
    for ((pais, capital) in paises) {
        println("La capital de $pais es $capital")
    }
}

// Ejercicio 6: Concatenar nombre y edad
fun ejercicio6() {
    fun saludo(nombre: String, edad: Int): String {
        return "Hola, $nombre. Tienes $edad años."
    }
    val mensaje = saludo("Carlos", 24)
    println(mensaje)
}

// Ejercicio 7: Clasificar un número con when
fun ejercicio7() {
    val numero = -3
    val clasificacion = when {
        numero < 0 -> "Negativo"
        numero == 0 -> "Cero"
        else -> "Positivo"
    }
    println("El número $numero es: $clasificacion")
}

// Ejercicio 8: Comparar dos números
fun ejercicio8() {
    val a = 10
    val b = 20
    if (a == b) {
        println("Los números son iguales")
    } else if (a > b) {
        println("$a es mayor que $b")
    } else {
        println("$b es mayor que $a")
    }
}

// Ejercicio 9: Multiplicar elementos de una lista por 2
fun ejercicio9() {
    val lista = listOf(2, 4, 6, 8, 10)
    val listaMultiplicada = lista.map { it * 2 }
    println("Lista original: $lista")
    println("Lista multiplicada por 2: $listaMultiplicada")
}

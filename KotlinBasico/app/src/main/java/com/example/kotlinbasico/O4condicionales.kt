package com.example.kotlinbasico

fun main() {
    println("Sentencias o condicionales")
    print("a:")
    val a = readln().toInt()
    print("b:")
    val b = readln().toInt()

    println("Sentencia if")
    if (false)
        println("La sentencia se cumplio")
    else
        println("La sentencia no se cumplio")

    println("Sentencia if else")

    var comparacion = (a < b)

    if (comparacion)
        println("a es menor que b")
    else
        println("a es mayor que b")

    if ((a < b))
        println("A es menor que B")
    else
        println("A es mayor que B")

    println("Sentencia if else if")
    if (comparacion)
        println(comparacion)
    else if (a == b)
        println("no use la var comparacion")
    else
        println(comparacion)


    println("Sentencia when")
    println("Ingresa tu nombre para ver tu salario")
    val nombre = readln()
    when (nombre) {
        "Dair" -> println("Tu salario es de 1000")
        "Maria" -> println("Tu salario es de 2000")
        "Juan" -> println("Tu salario es de 3000")
        "Jorge" ->{
            println("Tu salario base es de 4000")
            println("Tu salario con bono es de 5000")
            println("tu salario total es de 45000")
        }
        else -> println("No se encontro tu nombre")

    }

}
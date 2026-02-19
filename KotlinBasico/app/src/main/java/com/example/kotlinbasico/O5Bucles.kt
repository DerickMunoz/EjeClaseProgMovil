package com.example.kotlinbasico

fun main() {
    println("ciclos o bucles")
    println("Ciclo for")
    for (i in 1..5)
        println(i)

    val nombre = "Dair"
    for (i in 0..nombre.length - 1)
        println(nombre[i])

    for (letra in nombre)
        println(letra)

    nombre.forEach { letra -> print(letra) }
    nombre.forEach { print(it) }

    println("ciclos while y do while")
    var indice = 0
    while (indice < nombre.length) {
        println("indice: $indice = ${nombre[indice]}")
        indice++

    indice=1
        do{
            indice--
            println("xxxxxxxIndice: $indice = ${nombre[indice]}")
        }while (indice>0)
    }
}
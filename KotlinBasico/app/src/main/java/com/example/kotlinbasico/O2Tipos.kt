package com.example.kotlinbasico

fun main(){
    //Variables bulaneas
    val soyPatepluma=true
    println("soy un patePluma $soyPatepluma")

    println("Numero enteros ")
    var entero: Int = 120
    println("valores enteros $entero")

    val milisegundo: Long = 21_474836_271L
    println("valor de milisegundo $milisegundo")

    println("numero decimales")
    val pi: Float = 3.1416f
    println("valor de pi es $pi")

    println("Cadena de caracteres")
    val nombre: String = "Dair"
    println("valor de nombre $nombre")
    val casosEspeciales: String = "hola soy \\n Dair\""
    println(": $casosEspeciales")

    println("Concatenacion")
    print("Ingrese su nombre: ")
    val NombreCompleto = readln()
    println("Hola $NombreCompleto")
    println("hola" +NombreCompleto)

    println("NULABILIDAD")
    var sobreNombre : String? = null
    sobreNombre= "Macaco"
    println("La longitud de mi sobre nombre es ${sobreNombre.length}")
    sobreNombre= null
    println("La longitud de mi sobre nombre es ${sobreNombre?.length}")



}
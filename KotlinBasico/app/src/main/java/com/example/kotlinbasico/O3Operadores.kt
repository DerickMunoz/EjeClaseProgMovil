package com.example.kotlinbasico

fun main(){
    println("Operadores Elvis")
    var version: Int? = 3
    println("version actual es $version")
    version=null
    println("version actual es $version ")
    println("La version actual es ${version?:0}")

    println("Operadores aritmeticos")
    print("ingrese un numero: ")
    val numero1= readln().toInt()
    print("ingrese otro numero: ")
    val numero2= readln().toInt()
    println("La suma es ${numero1+numero2}")

    println("Operadores de incremento")
    var x: Int = 10
    var xIncremento= ++x
    var xDecremento= x--

    println(x++)
    println(x--)

    println("Operadores de igualdad")
    var esIgual: Boolean = (3==3)
    println(esIgual)
    var noIgual: Boolean = (3!=3)
    println(noIgual)

    println("Operadores logicos")
    val valorO=(1==1 || 1==5)
    println(valorO)

    val valorY=(1==1 && 1==5)
    println(valorY)

    val valorMenorOigual=(1<=3)
    println("Mayor que $valorMenorOigual")

    val valorMayorOigual=(3>=1)
    println("Menor que $valorMayorOigual")






}
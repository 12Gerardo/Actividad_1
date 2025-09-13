package com.example.mispracticas

class Datos {

    fun ejemplo()
    {
        var score : Int=0;
        val name: String ="Granol.."
        var num :Int=0
        val num2 : Int
        val r : Int

        println("ingrese un numero")
        num= readln().toInt()
        println("ingrese un numero")
        num2= readln().toInt()
        r=(num+num2)
        println("El resultado es: $r")

        println("El puntaje es: $score")

       score+=10
        println("Holaa: ${name}")

       println("El puntaje nuevo: ${score}")




    }
    fun suma(num : Int, num2 :Int): Int
    {
        val r = num+num2
        return  r
    }
}
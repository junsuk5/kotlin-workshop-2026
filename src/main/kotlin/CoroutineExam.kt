package com.survivalcoding

open class Weathers

class MyWeathers: Weathers() {
    fun tomorrow() {

    }
}

fun main() {
    val weathers1 = MyWeathers()
    val weathers2 = Weathers()
    weathers1.tomorrow()

    println(weathers1 === weathers2)

    println(Thread.currentThread())

    // 오래걸리늘 걸
    Thread.sleep(2000)

    println("Hello World!")
}
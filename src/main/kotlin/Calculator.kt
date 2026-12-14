package com.survivalcoding

class Calculator {
    fun add(a: Int, b: Int): Int {
        return a + b
    }

    fun subtract(a: Int, b: Int): Int {
        return a - b
    }
}

fun main() {
    val calculator = Calculator()
    println(calculator.add(2, 3))   // 5

    println(calculator.subtract(2, 3)) // -1
}
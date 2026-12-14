package com.survivalcoding

data class Person(
    val name: String,
    val age: Int,
)

fun main() {
    val person = Person(
        name = "Dmitry",
        age = 25,
    )

    val person2 = Person(
        name = "Dmitry",
        age = 25,
    )

    val person3 = person.copy(age = 30)

    println(person == person3)

    var num: Int = 10
    var num2 = 10   // 타입추론

    var double: Double = 10.0
    var double2 = 10.0

    double2 = num2.toDouble()


    println("Hello world!")
}
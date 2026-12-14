package com.survivalcoding

data class Person(
    val name: String,
    val age: Int,
)

fun main() {
    val items: List<Int> = listOf(1, 2, 3, 4, 5)

    for (item in items) {
        if (item % 2 == 0)
            println(item)
    }

    items.filter {
        it % 2 == 0
    }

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

enum class AuthState {
    AUTHENTICATED, UNAUTHENTICATED, UNKNOWN
}

fun something(authState: AuthState) {
    when (authState) {
        AuthState.AUTHENTICATED -> TODO()
        AuthState.UNAUTHENTICATED -> TODO()
        AuthState.UNKNOWN -> TODO()
    }
}
package com.survivalcoding

import kotlinx.coroutines.async
import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking
import kotlin.system.measureNanoTime

object Weathers

// 확장함수
suspend fun Weathers.tomorrow() {
    println("tomorrow start")
    delay(2000)
    println("tomorrow end")
}

//class MyWeathers: Weathers() {
//    fun tomorrow() {
//
//    }
//}

fun main() = runBlocking {
    val weathers1 = Weathers
    weathers1.tomorrow()

    println(Thread.currentThread())

    // 오래걸리늘 걸
//    Thread.sleep(2000)

    println("Hello World!")
}
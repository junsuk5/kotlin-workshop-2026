package com.survivalcoding.pokemon.data_source

class Response<T>(
    val statusCode: Int = 200,
    val headers: Map<String, String> = mapOf(),
    val body: T,
)
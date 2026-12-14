package com.survivalcoding.pokemon.repository

import com.survivalcoding.pokemon.model.Pokemon

interface PokemonRepository {
    suspend fun getPokemons(): List<Pokemon>
    suspend fun getPokemon(name: String): Pokemon?
}
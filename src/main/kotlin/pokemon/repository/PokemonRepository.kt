package pokemon.repository

import pokemon.model.Pokemon

interface PokemonRepository {
    suspend fun getPokemons(): List<Pokemon>
    suspend fun getPokemon(name: String): Pokemon?
}
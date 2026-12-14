package pokemon.repository

import pokemon.model.Pokemon

class PokemonRepositoryImpl: PokemonRepository {
    override suspend fun getPokemons(): List<Pokemon> {
        TODO("Not yet implemented")
    }

    override suspend fun getPokemon(name: String): Pokemon? {
        TODO("Not yet implemented")
    }
}
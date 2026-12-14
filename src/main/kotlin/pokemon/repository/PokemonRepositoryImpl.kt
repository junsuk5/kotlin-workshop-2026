package pokemon.repository

import pokemon.data_source.PokemonDataSource
import pokemon.mapper.toModel
import pokemon.model.Pokemon

class PokemonRepositoryImpl(
    private val dataSource: PokemonDataSource,
) : PokemonRepository {

    override suspend fun getPokemons(): List<Pokemon> {
        TODO("Not yet implemented")
    }

    override suspend fun getPokemon(name: String): Pokemon? {
        try {
            val response = dataSource.getPokemon(name)

            return if (response.statusCode == 200) {
                response.body.toModel()
            } else {
                null
            }
        } catch (e: Exception) {
            return null
        }
    }
}
package pokemon.data_source

import com.survivalcoding.pokemon.data_source.Response
import pokemon.dto.PokemonDto

interface PokemonDataSource {
    suspend fun getPokemon(name: String): Response<PokemonDto>
}
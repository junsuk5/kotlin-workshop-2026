package pokemon.data_source

import pokemon.dto.PokemonDto

class FakePokemonDataSource: PokemonDataSource {
    override suspend fun getPokemon(name: String): Response<PokemonDto> {
        return Response(
            statusCode = 200,
            body = PokemonDto(
                name = "eevee",
            )
        )
    }
}
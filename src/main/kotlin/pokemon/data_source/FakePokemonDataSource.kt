package pokemon.data_source

import pokemon.dto.PokemonDto

class FakePokemonDataSource : PokemonDataSource {
    override suspend fun getPokemon(name: String): Response<PokemonDto> {
        return Response(
            statusCode = 200,
            body = PokemonDto(
                name = "eevee",
            )
        )
    }
}

class FakeFailurePokemonDataSource : PokemonDataSource {
    override suspend fun getPokemon(name: String): Response<PokemonDto> {
        if (name == "test") {
            return Response(
                statusCode = 404,
                body = PokemonDto()
            )
        }

        throw Exception("네트워크 에러")
    }
}
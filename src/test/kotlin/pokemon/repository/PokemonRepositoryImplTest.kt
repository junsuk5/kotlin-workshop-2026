package pokemon.repository

import kotlinx.coroutines.runBlocking
import org.junit.jupiter.api.Test
import pokemon.data_source.FakeFailurePokemonDataSource
import pokemon.data_source.FakePokemonDataSource
import pokemon.model.Pokemon
import kotlin.test.assertEquals

class PokemonRepositoryImplTest {
    @Test
    fun `제대로 된 이름으로 검색하면 결과가 잘 나와야 한다`() = runBlocking {
        val repository: PokemonRepository = PokemonRepositoryImpl(
            FakePokemonDataSource()
        )

        val pokemon: Pokemon? = repository.getPokemon("eevee")

        assertEquals("eevee", pokemon?.name)
    }

    @Test
    fun `test 로 검색하면 null이 나와야 한다`() = runBlocking {
        val repository: PokemonRepository = PokemonRepositoryImpl(
            FakeFailurePokemonDataSource()
        )

        val pokemon: Pokemon? = repository.getPokemon("test")

        assertEquals(null, pokemon)
    }

    @Test
    fun `test 이외의 것을 검색하면 Exception 발생해야 된다`() = runBlocking {
        val repository: PokemonRepository = PokemonRepositoryImpl(
            FakeFailurePokemonDataSource()
        )
    }
}
package pokemon.mapper

import pokemon.dto.PokemonDto
import pokemon.model.Pokemon

fun PokemonDto.toModel(): Pokemon {
    return Pokemon(
        name = name ?: "Unknown",
        imageUrl = sprites?.other
            ?.officialArtwork
            ?.frontDefault
            ?: "Unknown",
    )
}
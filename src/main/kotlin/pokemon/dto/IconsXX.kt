package pokemon.dto


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class IconsXX(
    @SerialName("front_default")
    val frontDefault: Any?,
    @SerialName("front_shiny")
    val frontShiny: Any?
)
package pokemon.dto


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Champions(
    @SerialName("back_default")
    val backDefault: Any?,
    @SerialName("back_female")
    val backFemale: Any?,
    @SerialName("back_shiny")
    val backShiny: Any?,
    @SerialName("back_shiny_female")
    val backShinyFemale: Any?,
    @SerialName("front_default")
    val frontDefault: Any?,
    @SerialName("front_female")
    val frontFemale: Any?,
    @SerialName("front_shiny")
    val frontShiny: Any?,
    @SerialName("front_shiny_female")
    val frontShinyFemale: Any?,
    @SerialName("icons")
    val icons: IconsXX?
)
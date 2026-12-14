package pokemon.dto


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class GenerationIi(
    @SerialName("gold-and-silver")
    val goldAndSilver: GoldAndSilver?
)
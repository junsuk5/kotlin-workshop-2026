package pokemon.dto


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class GenerationIiX(
    @SerialName("crystal")
    val crystal: Crystal?,
    @SerialName("gold")
    val gold: Gold?,
    @SerialName("silver")
    val silver: Silver?
)
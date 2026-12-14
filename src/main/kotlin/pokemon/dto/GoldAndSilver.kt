package pokemon.dto


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class GoldAndSilver(
    @SerialName("front_default")
    val frontDefault: Any?
)
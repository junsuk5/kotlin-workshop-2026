package pokemon.dto


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class RedAndGreen(
    @SerialName("front_default")
    val frontDefault: String?
)
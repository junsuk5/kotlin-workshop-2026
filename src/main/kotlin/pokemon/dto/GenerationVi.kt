package pokemon.dto


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class GenerationVi(
    @SerialName("icons")
    val icons: IconsXXXXXX?,
    @SerialName("omega-ruby-alpha-sapphire")
    val omegaRubyAlphaSapphire: OmegaRubyAlphaSapphire?,
    @SerialName("x-y")
    val xY: XY?
)
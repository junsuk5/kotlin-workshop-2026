package pokemon.dto


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class VersionGroupDetail(
    @SerialName("enhancement_level")
    val enhancementLevel: Int?,
    @SerialName("level_learned_at")
    val levelLearnedAt: Int?,
    @SerialName("move_learn_method")
    val moveLearnMethod: MoveLearnMethod?,
    @SerialName("order")
    val order: Int?,
    @SerialName("version_group")
    val versionGroup: VersionGroup?
)
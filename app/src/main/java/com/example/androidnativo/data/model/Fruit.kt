import kotlinx.serialization.Serializable

@Serializable
data class Fruit(
    val Id: Int,
    val Title: String,
    val Subtitle: String,
    val Description: String
)

import com.google.gson.annotations.SerializedName

data class PhotoDTO(
    @SerializedName("limit")
    val limit: Int?,
    @SerializedName("message")
    val message: String?,
    @SerializedName("offset")
    val offset: Int?,
    @SerializedName("photos")
    val photos: List<Photo>?,
    @SerializedName("success")
    val success: Boolean?,
    @SerializedName("total_photos")
    val totalPhotos: Int?
)
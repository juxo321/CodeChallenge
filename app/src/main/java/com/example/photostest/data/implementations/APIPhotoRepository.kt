package com.example.photostest.data.implementations

import androidx.compose.animation.core.rememberTransition
import com.example.photostest.data.network.RetrofitHelper
import com.example.photostest.data.sources.PhotosAPI
import com.example.photostest.domain.contracts.IPhotoRepository
import com.example.photostest.domain.models.PhotoItem
import retrofit2.create
import kotlin.collections.emptyList

class APIPhotoRepository : IPhotoRepository {

    val api = RetrofitHelper.retrofit.create<PhotosAPI>()

    override suspend fun getPhotos(): List<PhotoItem> {
        return try {
            val result = api.getPhotos()
            return result.photos?.map { PhotoItem(it.url ?: "", it.description ?: "No description") } ?: emptyList()
        } catch (e: Exception){
            //Must deep dive in specific exceptions and error handling
            emptyList()
        }
    }
}
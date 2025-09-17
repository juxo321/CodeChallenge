package com.example.photostest.data.sources

import PhotoDTO
import retrofit2.http.GET

interface PhotosAPI {
    @GET("v1/sample-data/photos")
    suspend fun getPhotos() : PhotoDTO
}
package com.example.photostest.domain.contracts

import com.example.photostest.domain.models.PhotoItem

interface IPhotoRepository {
    suspend fun getPhotos(): List<PhotoItem>
}
package com.example.photostest.domain.models

import kotlinx.serialization.descriptors.SerialDescriptor

data class PhotoItem(val photo: String, val description: String)
package com.example.photostest.ui

import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.photostest.data.implementations.APIPhotoRepository
import com.example.photostest.domain.contracts.IPhotoRepository
import com.example.photostest.domain.models.PhotoItem
import kotlinx.coroutines.launch

class MainViewModel : ViewModel() {

    //Must inject repo

    private val repository: IPhotoRepository = APIPhotoRepository()

    private val _photoList = mutableStateListOf<PhotoItem>()
    val photoList : SnapshotStateList<PhotoItem>
        get() = _photoList


    //Here we must check for errors and show them in the ui
    fun getPhotos(){
        viewModelScope.launch {
            val response = repository.getPhotos()
            _photoList.clear()
            _photoList.addAll(response)
        }
    }
}
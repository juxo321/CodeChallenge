package com.example.photostest

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.photostest.ui.MainViewModel
import com.example.photostest.ui.theme.PhotostestTheme
import com.skydoves.landscapist.ImageOptions
import com.skydoves.landscapist.glide.GlideImage

class MainActivity : ComponentActivity() {
    //This must be injected as well
    private val viewModel = MainViewModel()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PhotostestTheme {

                val photos = remember { viewModel.photoList }

                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    LazyColumn(modifier = Modifier.fillMaxWidth().padding(innerPadding),
                        verticalArrangement = Arrangement.spacedBy(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally){
                        items(photos){
                            Card(modifier = Modifier.fillMaxWidth(0.9f)) {
                                GlideImage(imageModel = {it.photo},
                                    modifier = Modifier.fillMaxWidth(),
                                    imageOptions = ImageOptions(
                                        contentScale = ContentScale.Crop
                                    )
                                )
                                Text(modifier = Modifier.padding(8.dp) , text = it.description)
                            }
                        }
                    }
                }

                LaunchedEffect(Unit) {
                    viewModel.getPhotos()
                }
            }
        }
    }
}
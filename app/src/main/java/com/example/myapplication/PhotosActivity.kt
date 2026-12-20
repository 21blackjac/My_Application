package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity

class PhotosActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_photos)
        PageNav.bind(this, PageNav.PHOTOS)
    }
}

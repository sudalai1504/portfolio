package com.example.porrtfolioapp

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.porrtfolioapp.Adapter.coffeshopadapter

class pinktaxiappscreenshotview : AppCompatActivity() {
    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: coffeshopadapter
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_pinktaxiappscreenshotview)
        recyclerView = findViewById(R.id.pinktaxirecyclerView)

        // ✅ Convert Google Drive links into direct-viewable image URLs
        val imageList = listOf(
            "https://drive.google.com/uc?export=view&id=1jI2aNRI6bF8VWInun7BRQqB9Q3IP1rEH",
            "https://drive.google.com/uc?export=view&id=1RZMYL1-1Esb_71G4o3QlbKHssRWfdGj9",
            "https://drive.google.com/uc?export=view&id=1pWnjDRB5G6O1RBZwNRBVnrnEQOY5EvoM",
            "https://drive.google.com/uc?export=view&id=10Lm_-woejxCQSAA7BMJ9uXGwHxvDHTZh"
        )
        adapter = coffeshopadapter(imageList)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter
    }
}

package com.example.porrtfolioapp

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.porrtfolioapp.Adapter.coffeshopadapter

class coffeshopappscreenshotview : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: coffeshopadapter

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_coffeshopappscreenshotview)

        recyclerView = findViewById(R.id.cofeeshoprecyclerView)

        // ✅ Convert Google Drive links into direct-viewable image URLs
        val imageList = listOf(
            "https://drive.google.com/uc?export=view&id=1qQapUiVHYsrnh0K7EofK8QxLSSjg0wjA",
            "https://drive.google.com/uc?export=view&id=1LguEzU9XtKTU5mLfbndXudD15GxVP5LN",
            "https://drive.google.com/uc?export=view&id=1cVQJQYsgwA-IuT0l_5m5C6BB9kwNkLgN",
            "https://drive.google.com/uc?export=view&id=168f3u4lahvILoDwxt-MLWJ45-sIe-gD_",
            "https://drive.google.com/uc?export=view&id=1C8EO5wX_957p0xdVa-lveZMdsYZveQn8"
        )

        adapter = coffeshopadapter(imageList)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter
    }
}

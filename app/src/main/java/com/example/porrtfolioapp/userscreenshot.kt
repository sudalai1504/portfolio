package com.example.porrtfolioapp

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.porrtfolioapp.Adapter.MyAdapter

class userscreenshot : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: MyAdapter
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_userscreenshot)
        recyclerView = findViewById(R.id.userrecyclerView)

        // Example: use drawable images
        val imageList = listOf(
            R.drawable.ownerlogin,
            R.drawable.owner2,
            R.drawable.owner3,
            R.drawable.owner4,
            R.drawable.owner5,
            R.drawable.owner6
        )

        adapter = MyAdapter(imageList)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter
    }
}
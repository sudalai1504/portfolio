package com.example.porrtfolioapp

import android.graphics.Color
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.porrtfolioapp.Adapter.layoutadapter.ViewPagerAdapter
import com.example.porrtfolioapp.databinding.ActivityGithubBinding
import com.google.android.material.tabs.TabLayoutMediator

class Github : AppCompatActivity() {

    private lateinit var binding: ActivityGithubBinding
    private lateinit var adapter: ViewPagerAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityGithubBinding.inflate(layoutInflater)
        setContentView(binding.root)

        adapter = ViewPagerAdapter(this)
        binding.viewPager.adapter = adapter

        val tabTitles = arrayOf("Kotlin UI", "Flutter UI")


        binding.tabLayout.setTabTextColors(
            Color.WHITE,
            Color.RED
        )

        TabLayoutMediator(binding.tabLayout, binding.viewPager) { tab, position ->
            tab.text = tabTitles[position]
        }.attach()
    }
}

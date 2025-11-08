package com.example.porrtfolioapp.FRAGMENT

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.porrtfolioapp.FRAGMENT.Adapter.KotlinAdapter
import com.example.porrtfolioapp.FRAGMENT.Modelclass.FlutterModel
import com.example.porrtfolioapp.R

class KotlinFragment : Fragment() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: KotlinAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        val view = inflater.inflate(R.layout.fragment_flutter, container, false)

        recyclerView = view.findViewById(R.id.projectsRecyclerView)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())

        // Sample Kotlin project list with updated Drive URL
        val kotlinList = listOf(
            FlutterModel(
                "Pink Taxi",
                "Quick and comfortable rides.",
                "SOS button, Female drivers, Real-time tracking.",
                "https://drive.google.com/uc?export=view&id=1jI2aNRI6bF8VWInun7BRQqB9Q3IP1rEH", // updated URL
                "https://your-screenshot-url.com", // replace with your app screenshot
                "https://play.google.com/store/apps/details?id=yourapp" // replace with your app link
            )
        )

        adapter = KotlinAdapter(kotlinList)
        recyclerView.adapter = adapter

        return view
    }
}

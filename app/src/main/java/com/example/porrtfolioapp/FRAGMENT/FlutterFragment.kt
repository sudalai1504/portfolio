package com.example.porrtfolioapp.FRAGMENT


import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.porrtfolioapp.FRAGMENT.Adapter.FlutterAdapter
import com.example.porrtfolioapp.FRAGMENT.Modelclass.FlutterModel
import com.example.porrtfolioapp.R

class FlutterFragment : Fragment() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: FlutterAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        val view = inflater.inflate(R.layout.fragment_flutter, container, false)

        recyclerView = view.findViewById(R.id.projectsRecyclerView)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())

        val flutterList = listOf(
            FlutterModel(
                "Coffee & Cake Order App",
                "Freshly brewed coffee and delicious cakes delivered to your doorstep.",
                "Instant order updates & delivery tracking",
                "https://drive.google.com/uc?export=view&id=1qQapUiVHYsrnh0K7EofK8QxLSSjg0wjA", // replace with your own image link
                "https://your-screenshot-url.com", // replace with your app screenshot
                "https://play.google.com/store/apps/details?id=yourapp" // replace with your app link
            )

        )


        adapter = FlutterAdapter(flutterList)
        recyclerView.adapter = adapter

        return view
    }
}

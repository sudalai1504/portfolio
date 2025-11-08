package com.example.porrtfolioapp

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.porrtfolioapp.Adapter.ProjectAdapter
import com.example.porrtfolioapp.Modelclass.Project

class project : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_project)

//        val project = findViewById<TextView>(R.id.tabProjects)
//        project.setOnClickListener {
//            val intent = Intent(this, project::class.java)
//            startActivity(intent)
//        }
        // RecyclerView
        val recyclerView = findViewById<RecyclerView>(R.id.projectsRecyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)

        // Project list
        val projects = listOf(
            Project(
                "One 2 One - User App",
                "Taxi booking app for customers with live tracking.",
                listOf(
                    "Search & book rides (Oneway / Roundtrip)",
                    "Real-time driver tracking",
                    "Multiple payment options",
                    "Ride history & invoices",
                    "Ratings & reviews"
                ),
                R.drawable.userlogin// replace with your drawable
            ),
            Project(
                "One 2 One - Driver App",
                "App for drivers to manage bookings & earnings.",
                listOf(
                    "Trip request notification",
                    "Accept / Reject rides",
                    "In-app navigation support",
                    "Earnings dashboard & trip history",
                    "Online / Offline availability toggle"
                ),
                R.drawable.driver
            ),
            Project(
                "One 2 One - Owner App",
                "App for vehicle owners to manage their fleet.",
                listOf(
                    "Manage assigned drivers",
                    "Track active vehicles",
                    "View revenue & reports",
                    "Maintenance reminders",
                    "Payout & settlements"
                ),
                R.drawable.ownerlogin
            ),
//            Project(
//                "One 2 One - Admin App",
//                "Admin panel for managing the entire platform.",
//                listOf(
//                    "User & driver management",
//                    "Booking monitoring (live map view)",
//                    "Payment & commission handling",
//                    "Offers & promo code management",
//                    "Analytics & performance reports"
//                ),
//                R.drawable.driver // using driver drawable instead of admin
//            )
        )

        // Attach adapter
        recyclerView.adapter = ProjectAdapter(projects)
    }
}

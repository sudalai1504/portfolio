package com.example.porrtfolioapp.Adapter

import android.content.Intent
import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.porrtfolioapp.Modelclass.Project
import com.example.porrtfolioapp.R
import com.example.porrtfolioapp.driverappscreenshot
import com.example.porrtfolioapp.ownerscreenshot
import com.example.porrtfolioapp.userscreenshot

class ProjectAdapter(
    private val projects: List<Project>
) : RecyclerView.Adapter<ProjectAdapter.ProjectViewHolder>() {

    inner class ProjectViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val title: TextView = itemView.findViewById(R.id.projectTitle)
        val shortDesc: TextView = itemView.findViewById(R.id.projectShort)
        val btnViewApp: Button = itemView.findViewById(R.id.btnViewApp)
        val btnVisitWebsite: Button = itemView.findViewById(R.id.btnVisitWebsite)
        val phoneMockup: ImageView = itemView.findViewById(R.id.phoneMockup)
        val featuresLayout: LinearLayout = itemView.findViewById(R.id.driver_bullets)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProjectViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_project, parent, false)
        return ProjectViewHolder(view)
    }

    override fun onBindViewHolder(holder: ProjectViewHolder, position: Int) {
        val project = projects[position]
        holder.title.text = project.title
        holder.shortDesc.text = project.shortDesc
        holder.phoneMockup.setImageResource(project.phoneImageRes)

        // Clear old features when recycled
        holder.featuresLayout.removeAllViews()
        project.features.forEach { feature ->
            val textView = TextView(holder.itemView.context).apply {
                text = "• $feature"
                setTextColor(ContextCompat.getColor(holder.itemView.context, R.color.white))
                textSize = 14f
            }
            holder.featuresLayout.addView(textView)
        }

        val context = holder.itemView.context

        // 🔹 App Screenshot Button
        holder.btnViewApp.setOnClickListener {
            val intent = when (project.title) {
                "One 2 One - Driver App" -> Intent(context, driverappscreenshot::class.java)
                "One 2 One - Owner Apps" -> Intent(context, ownerscreenshot::class.java)
                else -> Intent(context, userscreenshot::class.java)
            }
            intent.putExtra("PROJECT_TITLE", project.title)
            context.startActivity(intent)
        }

        // 🔹 Visit Website Button (opens Play Store or link)
        holder.btnVisitWebsite.setOnClickListener {
            val url = when (project.title) {
                "One 2 One - Driver App" ->
                    "https://play.google.com/store/apps/details?id=com.one2onetaxi.driver"
                "One 2 One - Owner App" ->
                    "https://play.google.com/store/apps/details?id=com.one2onetaxi.owner"
                else ->
                    "https://play.google.com/store/apps/details?id=com.one2onetaxi.user"
            }
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
            context.startActivity(intent)
        }
    }

    override fun getItemCount(): Int = projects.size
}

package com.example.porrtfolioapp.FRAGMENT.Adapter

import android.content.Intent
import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.porrtfolioapp.FRAGMENT.Modelclass.FlutterModel
import com.example.porrtfolioapp.R
import com.example.porrtfolioapp.coffeshopappscreenshotview
import com.example.porrtfolioapp.pinktaxiappscreenshotview

class KotlinAdapter(private val list: List<FlutterModel>) :
    RecyclerView.Adapter<KotlinAdapter.ViewHolder>() {

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val title: TextView = itemView.findViewById(R.id.projectTitle)
        val short: TextView = itemView.findViewById(R.id.projectShort)
        val feature: TextView = itemView.findViewById(R.id.projectFeature)
        val image: ImageView = itemView.findViewById(R.id.phoneMockup)
        val btnScreenshot: Button = itemView.findViewById(R.id.btnViewApp)
        val btnPlaystore: Button = itemView.findViewById(R.id.btnVisitWebsite)
        val Apk: Button = itemView.findViewById(R.id.btnapk)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_flutter, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(h: ViewHolder, position: Int) {
        val item = list[position]

        h.title.text = item.title
        h.short.text = item.shortDesc
        h.feature.text = item.feature

        // Load image using Glide
        Glide.with(h.itemView.context)
            .load(item.imageUrl)
            .into(h.image)

        h.btnScreenshot.setOnClickListener {
            val intent = Intent(it.context, pinktaxiappscreenshotview::class.java)
            it.context.startActivity(intent)
        }

        h.Apk.setOnClickListener {
            val intent = Intent(
                Intent.ACTION_VIEW,
                Uri.parse("https://drive.google.com/file/d/1eKH7FXk-1rao1YxsNFvDGP-LgWAuxXh6/view?usp=sharing")
            )
            it.context.startActivity(intent)
        }

        h.btnPlaystore.setOnClickListener {
            val intent = Intent(
                Intent.ACTION_VIEW,
                Uri.parse("https://github.com/sudalai1504/coffeeapp")
            )
            it.context.startActivity(intent)
        }
    }

    override fun getItemCount(): Int = list.size
}

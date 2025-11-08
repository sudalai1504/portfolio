package com.example.porrtfolioapp.Adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.porrtfolioapp.R
import com.example.porrtfolioapp.Modelclass.Skill

class SkillsAdapter(private val skills: List<Skill>) :
    RecyclerView.Adapter<SkillsAdapter.SkillViewHolder>() {

    inner class SkillViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvSkill: TextView = itemView.findViewById(R.id.tvSkill)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SkillViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_skill, parent, false)
        return SkillViewHolder(view)
    }

    override fun onBindViewHolder(holder: SkillViewHolder, position: Int) {
        holder.tvSkill.text = skills[position].iconWithText
    }

    override fun getItemCount(): Int = skills.size
}
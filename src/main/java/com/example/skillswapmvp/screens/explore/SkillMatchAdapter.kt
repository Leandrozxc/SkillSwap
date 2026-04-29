package com.example.skillswapmvp.screens.explore

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.skillswapmvp.R
import com.example.skillswapmvp.data.models.SkillMatch

class SkillMatchAdapter(
    private var matches: List<SkillMatch>,
    private val onRequestSwap: (SkillMatch) -> Unit
) : RecyclerView.Adapter<SkillMatchAdapter.SkillMatchViewHolder>() {

    inner class SkillMatchViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvName: TextView = itemView.findViewById(R.id.tvMatchName)
        val tvCourse: TextView = itemView.findViewById(R.id.tvMatchCourse)
        val tvOffered: TextView = itemView.findViewById(R.id.tvSkillOffered)
        val tvWanted: TextView = itemView.findViewById(R.id.tvSkillWanted)
        val tvMatchPercent: TextView = itemView.findViewById(R.id.tvMatchPercent)
        val btnRequestSwap: Button = itemView.findViewById(R.id.btnRequestSwap)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SkillMatchViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_skill_match, parent, false)
        return SkillMatchViewHolder(view)
    }

    override fun onBindViewHolder(holder: SkillMatchViewHolder, position: Int) {
        val match = matches[position]
        holder.tvName.text = match.name
        holder.tvCourse.text = "${match.course} · ${match.yearLevel}"
        holder.tvOffered.text = "Offers: ${match.skillOffered}"
        holder.tvWanted.text = "Wants: ${match.skillWanted}"
        holder.tvMatchPercent.text = "${match.matchPercent}% Match"
        holder.btnRequestSwap.setOnClickListener { onRequestSwap(match) }
    }

    override fun getItemCount(): Int = matches.size

    fun updateData(newMatches: List<SkillMatch>) {
        matches = newMatches
        notifyDataSetChanged()
    }
}
package com.example.optimus

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import coil3.load
import com.google.android.material.switchmaterial.SwitchMaterial
import com.google.firebase.database.FirebaseDatabase

class StructureAdapter (private val structures: List<Structure>):
    RecyclerView.Adapter<StructureAdapter.StructureVisiteurViewHolder>()  {
    class StructureVisiteurViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val imageView: ImageView = view.findViewById(R.id.ivStructure)
        val nomStructure: TextView = view.findViewById(R.id.tvName)
        val nomAdresse: TextView = view.findViewById(R.id.tvCity)
        val heureOuverture: TextView = view.findViewById(R.id.tvHoursO)
        val heureFermeture: TextView = view.findViewById(R.id.tvHoursC)
        val statusActuelle: TextView = view.findViewById(R.id.tvStatus)

    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): StructureAdapter.StructureVisiteurViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_structure, parent, false)
        return StructureAdapter.StructureVisiteurViewHolder(view)
    }

    override fun onBindViewHolder(holder: StructureAdapter.StructureVisiteurViewHolder, position: Int) {
        val structure = structures[position]
        holder.imageView.load(structures[position].image?.replace("http://","https://"))
        holder.nomStructure.text = structure.nomStructure
        //holder.nomCategory.text = structure.nomCategorie
        holder.nomAdresse.text = structure.nomAdresse
        holder.heureOuverture.text = structure.heureOuverture
        holder.statusActuelle.text = if (structure.isOpen) "Ouvert" else "Fermé"
        holder.statusActuelle.setTextColor(
            if (structure.isOpen) Color.parseColor("#4CAF50") else Color.parseColor("#F44336")
        )
        holder.heureFermeture.text = structure.heureFermeture


    }

    override fun getItemCount() = structures.size
}
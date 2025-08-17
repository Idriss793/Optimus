package com.example.optimus

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.ImageView
import android.widget.Spinner
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import coil3.load
import com.google.android.material.switchmaterial.SwitchMaterial
import com.google.firebase.database.FirebaseDatabase

class StructureProprietaireAdapter(private val structures: List<Structure>):
    RecyclerView.Adapter<StructureProprietaireAdapter.StructureViewHolder>() {
    class StructureViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val imageView: ImageView = view.findViewById(R.id.imgStructure)
        val nomStructure: TextView = view.findViewById(R.id.tvNameStructure)
        //val nomCategory: Spinner = view.findViewById(R.id.spinnerType)
        val nomAdresse: TextView = view.findViewById(R.id.tvAdresse)
        val heureOuverture: TextView = view.findViewById(R.id.tvHeureOuverture)
        val heureFermeture: TextView = view.findViewById(R.id.tvHeureFermeture)
        val switchOuvertFerme: SwitchMaterial = view.findViewById(R.id.switchOuvertFerme)

    }


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): StructureViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_structure_proprietaire, parent, false)
        return StructureViewHolder(view)
    }

    override fun onBindViewHolder(holder: StructureViewHolder, position: Int) {
        val structure = structures[position]
        holder.imageView.load(structures[position].image?.replace("http://","https://"))
        holder.nomStructure.text = structure.nomStructure
        //holder.nomCategory.text = structure.nomCategorie
        holder.nomAdresse.text = structure.nomAdresse
        holder.heureOuverture.text = structure.heureOuverture
        holder.heureFermeture.text = structure.heureFermeture

        // Adapter pour afficher la catégorie dans le Spinner
        //val adapter = ArrayAdapter(
            //holder.nomCategory.context,
            //android.R.layout.simple_spinner_item,
            //listOf(structure.tvcategory) // liste contenant une seule valeur
        //)
        //adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        //holder.nomCategory.adapter = adapter

        // ⚡ Déconnecter le listener précédent avant de réinitialiser l'état
        holder.switchOuvertFerme.setOnCheckedChangeListener(null)

        // Initialiser le Switch et le texte
        holder.switchOuvertFerme.isChecked = structure.isOpen
        holder.switchOuvertFerme.text = if (structure.isOpen) "Ouvert" else "Fermé"

        // Référence Firebase pour cette structure
        val dbRef = FirebaseDatabase.getInstance().getReference("structures").child(structure.id!!)

        // Listener pour changer le texte et mettre à jour Firebase
        holder.switchOuvertFerme.setOnCheckedChangeListener { _, isChecked ->
            holder.switchOuvertFerme.text = if (isChecked) "Ouvert" else "Fermé"
            structure.isOpen = isChecked // mettre à jour l'objet local

            // Mettre à jour Firebase
            val dbRef = FirebaseDatabase.getInstance().getReference("Structures").child(structure.id!!)
            dbRef.child("isOpen").setValue(isChecked)
                .addOnSuccessListener { }
                .addOnFailureListener { e -> e.printStackTrace() }
        }
    }

    override fun getItemCount() = structures.size
}
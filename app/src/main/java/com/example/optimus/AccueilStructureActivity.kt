package com.example.optimus

import android.annotation.SuppressLint
import android.content.ContentValues
import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.provider.MediaStore
import android.util.Log
import android.view.Gravity
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.RadioButton
import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.cloudinary.android.MediaManager
import com.cloudinary.android.callback.ErrorInfo
import com.cloudinary.android.callback.UploadCallback
import com.example.optimus.Structure
import com.google.firebase.Firebase
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import com.google.firebase.database.database
import java.text.DateFormat
import java.util.Calendar

class AccueilStructureActivity : AppCompatActivity() {
    private lateinit var structureArrayList: ArrayList<Structure>
    private lateinit var adapter: StructureProprietaireAdapter
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_accueil_structure)

        val btnAjouterStructure: Button = findViewById(R.id.btnAjouterStructure)

        //Création de l'évenement avec setOnClickListener
        btnAjouterStructure.setOnClickListener {
            //La variable intent nous permettra de naviguer d'une view a une autre ici de MainActivity a CameraActivity
            val intent = Intent(this,AjouterStructureActivity::class.java)

            //Le startActivity permet d'exécuter les instructutions présnet dans la vriable intent
            startActivity(intent)
        }
        //Initilisation
        structureArrayList = arrayListOf()
        adapter = StructureProprietaireAdapter(structureArrayList)

        val recyclerView: RecyclerView = findViewById(R.id.rvStructuresProprietaire)
        recyclerView.layoutManager = LinearLayoutManager(this)

        val query = FirebaseDatabase.getInstance().getReference("Structures").limitToFirst(100)
        query.addValueEventListener(object: ValueEventListener {
            @SuppressLint("NotifyDataSetChanged")
            override fun onDataChange(snapshot: DataSnapshot){
                if (snapshot.exists()){
                    structureArrayList.clear()
                    for(dataSnapshot in snapshot.children){
                        val signalementCollection = dataSnapshot.getValue(Structure::class.java)
                        signalementCollection?.let {
                            // si le champ n'existe pas dans Firebase, mettre true par défaut
                            if (dataSnapshot.child("isOpen").exists()) {
                                it.isOpen = dataSnapshot.child("isOpen").getValue(Boolean::class.java) ?: true
                            } else {
                                it.isOpen = true
                            }
                            structureArrayList.add(it)
                        }
                    }//fin for
                    adapter.notifyDataSetChanged()
                }//fin if
            }//fin fonction

            override fun onCancelled(error: DatabaseError) {
                //Toast.makeText(this,error.toString(),Taoast.LENGHT_LONG).show()
            }
        })//fin query


        recyclerView.adapter = adapter

    }



}

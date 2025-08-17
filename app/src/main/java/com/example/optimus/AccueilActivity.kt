package com.example.optimus

import android.annotation.SuppressLint
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener

class AccueilActivity : AppCompatActivity() {
    private lateinit var structureArrayList: ArrayList<Structure>
    private lateinit var adapter: StructureAdapter
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_accueil)

        //Initilisation
        structureArrayList = arrayListOf()
        adapter = StructureAdapter(structureArrayList)

        val recyclerView: RecyclerView = findViewById(R.id.rvStructures)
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
                            it.isOpen = dataSnapshot.child("isOpen").getValue(Boolean::class.java) ?: true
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

        //recyclerView.adapter = SignalementAdapter(signalementListe)
        recyclerView.adapter = adapter
    }
}
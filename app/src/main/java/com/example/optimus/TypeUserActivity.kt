package com.example.optimus

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button

class TypeUserActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_type_user)

        //Création d'une variable pour récupérer l'id du composant a utilisé avec findViewById
        val btnVisiteur: Button = findViewById(R.id.btnVisiteur)
        val btnStructure: Button = findViewById(R.id.btnStructure)

        //Création de l'évenement avec setOnClickListener
        btnVisiteur.setOnClickListener {
            //La variable intent nous permettra de naviguer d'une view a une autre ici de MainActivity a CameraActivity
            val intent = Intent(this,InscriptionActivity::class.java)

            //Le startActivity permet d'exécuter les instructutions présent dans la vriable intent
            startActivity(intent)
        }

        btnStructure.setOnClickListener {
            //La variable intent nous permettra de naviguer d'une view a une autre ici de MainActivity a CameraActivity
            val intent = Intent(this,InscriptionStructureActivity::class.java)

            //Le startActivity permet d'exécuter les instructutions présent dans la vriable intent
            startActivity(intent)
        }
    }
}
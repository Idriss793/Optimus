package com.example.optimus

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView

class WelcomeActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_welcome)

        //Création d'une variable pour récupérer l'id du composant a utilisé avec findViewById
        val btnConnexion: Button = findViewById(R.id.btnSeConnexion)
        val btnInscription: Button = findViewById(R.id.btnInscription)
        val btnSuivant: ImageView = findViewById(R.id.btnSuivant)

        //Création de l'évenement avec setOnClickListener
        btnConnexion.setOnClickListener {
            //La variable intent nous permettra de naviguer d'une view a une autre ici de MainActivity a CameraActivity
            val intent = Intent(this,ConnexionActivity::class.java)

            //Le startActivity permet d'exécuter les instructutions présent dans la vriable intent
            startActivity(intent)
        }

        btnInscription.setOnClickListener {
            //La variable intent nous permettra de naviguer d'une view a une autre ici de MainActivity a TypeUserActivity
            val intent = Intent(this,TypeUserActivity::class.java)

            //Le startActivity permet d'exécuter les instructutions présent dans la vriable intent
            startActivity(intent)
        }

        btnSuivant.setOnClickListener {
            //La variable intent nous permettra de naviguer d'une view a une autre ici de MainActivity a AccueilActivity
            val intent = Intent(this,AccueilActivity::class.java)

            //Le startActivity permet d'exécuter les instructutions présent dans la vriable intent
            startActivity(intent)
        }
    }
}
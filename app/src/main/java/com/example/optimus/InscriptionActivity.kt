package com.example.optimus

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.Gravity
import android.widget.Button
import android.widget.EditText
import android.widget.Toast

class InscriptionActivity : AppCompatActivity() {
    private lateinit var ptName:EditText
    private lateinit var ptUserEmail:EditText
    private lateinit var ptUserPassword:EditText
    private lateinit var ptConfirmUserPassword:EditText



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_inscription)

        //val btnInscription : Button = findViewById(R.id.ptInscription)

        //btnInscription.setOnClickListener {
            //La variable intent nous permettra de naviguer d'une view a une autre ici de MainActivity a AccueilActivity
            //val intent = Intent(this,AccueilActivity::class.java)

            //Le startActivity permet d'exécuter les instructutions présent dans la vriable intent
            //startActivity(intent)
        //}

        // Liaison avec les champs XML
        ptName = findViewById(R.id.ptName)
        ptUserEmail = findViewById(R.id.ptUserEmail)
        ptUserPassword = findViewById(R.id.ptUserPassword)
        ptConfirmUserPassword = findViewById(R.id.ptConfirmUserPassword)

        // Bouton inscription
        val btnInscription : Button = findViewById(R.id.btnInscription)
        btnInscription.setOnClickListener {
            val nameUser = ptName.text.toString().trim()
            val Email = ptUserEmail.text.toString().trim()
            val UserPassword = ptUserPassword.text.toString()
            val ConfirmUserPassword = ptConfirmUserPassword.text.toString()

            // Vérifications
            if (nameUser.isEmpty() || UserPassword.isEmpty() || ConfirmUserPassword.isEmpty()) {
                errorMessage("Veuillez remplir tous les champs")
                return@setOnClickListener
            }

            if (UserPassword != ConfirmUserPassword) {
                errorMessage("Les mots de passe ne correspondent pas")
                return@setOnClickListener
            }

            // Sauvegarde dans SharedPreferences
            //val sharedPref = getSharedPreferences("StructurePrefs", Context.MODE_PRIVATE)
            //with(sharedPref.edit()) {
            //putString("nom", nameUser)
            //putString("email", Email)
            //putString("userPassword", UserPassword)
            //putString("confirmUserPassword", ConfirmUserPassword)
            //apply()
            // }

            // Message succès
            successMessage("Inscription réussie !")

            // Redirection vers page suivante
            val intent = Intent(this, AccueilActivity::class.java)
            startActivity(intent)
            finish()
        }
    }

    private fun successMessage(message: String?) {
        val toast = Toast.makeText(this, message, Toast.LENGTH_LONG)
        toast.setGravity(Gravity.START, 200, 200)
        toast.show()
    }

    private fun errorMessage(message: String?) {
        val toast = Toast.makeText(this, "Erreur : $message", Toast.LENGTH_LONG)
        toast.setGravity(Gravity.START, 200, 200)
        toast.show()
    }
}
package com.example.optimus

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.Gravity
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class InscriptionStructureActivity : AppCompatActivity() {
    private lateinit var ptNamePro: EditText
    private lateinit var ptEmailStructure: EditText
    private lateinit var ptPhoneNumber: EditText
    private lateinit var ptPassword: EditText
    private lateinit var ptConfirmPassword: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_inscription_structure)

        // Liste déroulante
        //val item = listOf("Restaurant", "Pharmacies", "Magasins", "Boulangeries", "Banques")
        //val listDeroulante: Spinner = findViewById(R.id.spCategorie)

        //ptNomStructure = findViewById(R.id.ptNameStructure)
        //spCategorie = findViewById(R.id.spCategorie)
        //ptLocalisation = findViewById(R.id.ptLocalisation)

        ptNamePro = findViewById(R.id.ptNamePro)
        ptEmailStructure = findViewById(R.id.ptEmailStructure)
        ptPhoneNumber = findViewById(R.id.ptPhoneNumber)
        ptPassword = findViewById(R.id.ptPassword1)
        ptConfirmPassword = findViewById(R.id.ptConfirmPassword1)

        // Adapter Spinner
        //val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, item)
        //adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        //listDeroulante.adapter = adapter

        // Bouton inscription
        val btnInscriptionStructure: Button = findViewById(R.id.btnInscriptionStructure)
        btnInscriptionStructure.setOnClickListener {
            val nom = ptNamePro.text.toString().trim()
            //val categorie = spCategorie.selectedItem.toString()
            val localisation = ptEmailStructure.text.toString().trim()
            val password = ptPassword.text.toString()
            val confirmPassword = ptConfirmPassword.text.toString()

            // Vérifications
            if (nom.isEmpty() || localisation.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
                errorMessage("Veuillez remplir tous les champs")
                return@setOnClickListener
            }

            if (password != confirmPassword) {
                errorMessage("Les mots de passe ne correspondent pas")
                return@setOnClickListener
            }

            // Sauvegarde dans SharedPreferences
            //val sharedPref = getSharedPreferences("StructurePrefs", Context.MODE_PRIVATE)
            //with(sharedPref.edit()) {
                //putString("nomStructure", nom)
                //putString("categorie", categorie)
                //putString("localisation", localisation)
                //putString("motDePasse", password)
                //apply()
           // }

            // Message succès
            successMessage("Inscription réussie !")

            // Redirection vers page suivante
            val intent = Intent(this, AccueilStructureActivity::class.java)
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

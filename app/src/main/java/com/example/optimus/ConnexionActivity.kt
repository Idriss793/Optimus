package com.example.optimus

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.RadioButton
import android.widget.Toast

class ConnexionActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_connexion)

        val radioClient: RadioButton = findViewById(R.id.radioClient)
        val radioStructure: RadioButton = findViewById(R.id.radioStructure)
        val boutonConnexion: Button = findViewById(R.id.btnConnexion)

        boutonConnexion.setOnClickListener {
            when {
                radioClient.isChecked -> {
                    val intent = Intent(this, AccueilActivity::class.java)
                    startActivity(intent)
                }

                radioStructure.isChecked -> {
                    val intent = Intent(this, AccueilStructureActivity::class.java)
                    startActivity(intent)
                }

                else -> {
                    Toast.makeText(this, "Veuillez sélectionner une option", Toast.LENGTH_SHORT)
                        .show()
                }
            }
        }
    }
}
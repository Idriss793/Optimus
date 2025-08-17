package com.example.optimus

import android.annotation.SuppressLint
import android.app.TimePickerDialog
import android.content.ContentValues
import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.provider.MediaStore
import android.provider.OpenableColumns
import android.util.Log
import android.view.Gravity
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.Spinner
import android.widget.Toast
import androidx.core.content.ContentProviderCompat.requireContext
import com.cloudinary.android.MediaManager
import com.cloudinary.android.callback.ErrorInfo
import com.cloudinary.android.callback.UploadCallback
import com.google.firebase.Firebase
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.database
import java.text.DateFormat
import java.util.Calendar

class AjouterStructureActivity : AppCompatActivity() {

    private val RESULT_LOAD_IMAGE = 123
    private lateinit var database: DatabaseReference
    private var imageUri: Uri? = null
    private val cameraRequestId = 1222

    private lateinit var cadrePhoto: ImageView
    private lateinit var ptNomStructure: EditText
    private lateinit var nomCategory: Spinner
    private lateinit var ptAdress: EditText
    private lateinit var ptOuverture: EditText
    private lateinit var ptFermeture: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ajouter_structure)

        //connexion a la base de donné
        database = Firebase.database.reference

        //Récuperation de l'id des composant de mon front-end grâce a findViewById
        val btnCamera: Button = findViewById(R.id.buttonCamera)
        val btnGalleryPhone : Button = findViewById(R.id.buttonGalleryPhone)
        ptNomStructure = findViewById(R.id.inputNom)
        nomCategory = findViewById(R.id.spinnerType)
        ptAdress = findViewById(R.id.inputAdresse)
        ptOuverture = findViewById(R.id.Ouverture)
        ptFermeture = findViewById(R.id.Fermeture)
        val btnEnvoyer: Button  = findViewById(R.id.btnEnregistrer)

        // Listener pour l'heure d'ouverture
        ptOuverture.setOnClickListener {
            val calendar = Calendar.getInstance()
            val hour = calendar.get(Calendar.HOUR_OF_DAY)
            val minute = calendar.get(Calendar.MINUTE)

            TimePickerDialog(this, { _, selectedHour, selectedMinute ->
                ptOuverture.setText(String.format("%02d:%02d", selectedHour, selectedMinute))
            }, hour, minute, true).show()
        }

        // Listener pour l'heure de fermeture
        ptFermeture.setOnClickListener {
            val calendar = Calendar.getInstance()
            val hour = calendar.get(Calendar.HOUR_OF_DAY)
            val minute = calendar.get(Calendar.MINUTE)

            TimePickerDialog(this, { _, selectedHour, selectedMinute ->
                ptFermeture.setText(String.format("%02d:%02d", selectedHour, selectedMinute))
            }, hour, minute, true).show()
        }

        //Pour la liste déroulante

        val categories = listOf("Catégorie 1", "Catégorie 2", "Catégorie 3")

        val adapter = ArrayAdapter(
            this,
            R.layout.simple_spinner_dropdown_item,
            categories
        )

        adapter.setDropDownViewResource(R.layout.simple_spinner_dropdown_item)
        nomCategory.adapter = adapter

        btnEnvoyer.setOnClickListener {
            successMessage(ptNomStructure.text.toString())
            successMessage(nomCategory.toString())
            successMessage(ptAdress.toString())
            successMessage(ptOuverture.toString())
            successMessage(ptFermeture.toString())
            //ptNomVille.setText("AP3")
            uploadImageToCloudinary(imageUri)
            //saveData()
        }

        cadrePhoto = findViewById(R.id.imageStructure)
        val btnGallery: Button = findViewById(R.id.buttonGalleryPhone)

        //Pour ouvrir la camera du phone lorsque l'on clique sur le btn camera
        btnCamera.setOnClickListener{ view ->
            openCamera()
        }

        //Pour ouvrir la galery du phone
        btnGalleryPhone.setOnClickListener{
            val intent = Intent()
            intent.action = Intent.ACTION_GET_CONTENT
            intent.type = "image/*"
            startActivityForResult(intent, RESULT_LOAD_IMAGE)
        }

    }

    //TODO opens camera so that user can capture image
    private fun openCamera() {
        val values = ContentValues()
        values.put(MediaStore.Images.Media.TITLE, "New Picture")
        values.put(MediaStore.Images.Media.DESCRIPTION, "From the Camera")
        imageUri = this.contentResolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, values) //Modification de requiredActivity par this
        val cameraIntent = Intent(MediaStore.ACTION_IMAGE_CAPTURE)
        cameraIntent.putExtra(MediaStore.EXTRA_OUTPUT, imageUri)
        startActivityForResult(cameraIntent, cameraRequestId)
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)

        if(requestCode == cameraRequestId){
            //val image:Bitmap = data?.extras?.get("data") as Bitmap
            //Log.i(TAG, "onActivityResult: ")
            Log.e(ContentValues.TAG, "Example Item: " + data?.data)
            //imageUri  = data?.getStringExtra(MediaStore.EXTRA_OUTPUT) as Uri
            cadrePhoto.setImageURI(imageUri)
            //picker_image.setImageBitmap(image)
            if(imageUri != null) {
                successMessage("image loaded from Camera")
            }
            // extract the file name with extension
        }
        else if(requestCode == RESULT_LOAD_IMAGE)
        {
            imageUri = data?.data
            cadrePhoto.setImageURI(data?.data)
            successMessage("Image loaded from Gallery")
        }

    }

    //Fonction permettant d'afficher des petits messages(toast dans l'application)
    private fun successMessage(message: String?)
    {
        val toast = Toast.makeText(this, message, Toast.LENGTH_LONG) //Modification de "requireContext().applicationContext" par this
        toast.setGravity(Gravity.START, 200, 200)
        toast.show()
    }
    private fun errorMessage(message : String?)
    {
        val toast = Toast.makeText(this, "Une erreur c'est produite : $message", Toast.LENGTH_LONG) ////Modification de "requireContext().applicationContext" par this
        toast.setGravity(Gravity.START, 200, 200)
        toast.show()
    }

    //Pour récuperer l'heurer actuelle
    private fun currentDateTime():String?
    {
        val calendar = Calendar.getInstance().time
        return DateFormat.getDateTimeInstance().format(calendar)
    }

    //Pour enregister les donnée dans la data class
    private fun saveData(urlImage: String?)
    {
        val nomStructure = ptNomStructure.text.toString()
        val nomCategory = nomCategory.toString()
        val nomAdresse = ptAdress.text.toString()
        val heureOuverture = ptOuverture.text.toString()
        val heureFermeture = ptFermeture.text.toString()
        val dateHeure = currentDateTime()
        //val image = "ABC123"
        //objet représentant la connexion avec la base de donnée
        val id = database.push().key!!

        val Structures= Structure(id,urlImage,nomStructure,nomCategory,nomAdresse,heureOuverture,heureFermeture,dateHeure)
        database.child("Structures").child(id).setValue(Structures).addOnCompleteListener{
            val message ="Votre signalement a été envoyé avec succès"
            successMessage(message)
        }.addOnFailureListener{ err ->
            errorMessage(err.message)
        }

    }

    //Fonction permettant de recuperer le nom du fichier
    @SuppressLint("Range")
    private fun getFileName(context: Context, uri: Uri): String? {
        if (uri.scheme == "content") {
            val cursor = context.contentResolver.query(uri, null, null, null, null)
            cursor.use {
                if (cursor != null) {
                    if(cursor.moveToFirst()) {
                        return cursor.getString(cursor.getColumnIndex(OpenableColumns.DISPLAY_NAME))
                    }
                }
            }
        }
        return uri.path?.lastIndexOf('/')?.let { uri.path?.substring(it) }
    }


    //Function pour upload les image dans cloudinary
    private fun uploadImageToCloudinary(imageUri: Uri?){
        MediaManager.get().upload(imageUri).callback(object : UploadCallback
        {
            override fun onStart(requestId: String?) {

            }

            override fun onProgress(requestId: String?, bytes: Long, totalBytes: Long) {

            }

            override fun onSuccess(requestId: String?, resultData: MutableMap<Any?, Any?>?) {
                successMessage("Image uploaded successfully")
                val urlImage = resultData!!["url"] as String?
                successMessage(urlImage)
                //mvCom.setText(urlImage)
                saveData(urlImage)

            }

            override fun onError(requestId: String?, error: ErrorInfo?) {
                errorMessage("Image upload field")
            }

            override fun onReschedule(requestId: String?, error: ErrorInfo?) {


            }

        }).dispatch()
    }
}
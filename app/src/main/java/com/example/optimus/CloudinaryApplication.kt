package com.example.optimus

import android.app.Application
import com.cloudinary.android.MediaManager

class CloudinaryApplication: Application(){
    override fun onCreate() {
        super.onCreate()

        val config = HashMap<String, String>()
        config["cloud_name"] = "dkpr5ustf"
        config["api_key"] ="943279635892991"
        config["api_secret"] = "vKq1kZ3CqxEg_GhJ_dX7M7f0WJY"

        MediaManager.init(this, config)
    }
}
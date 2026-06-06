package com.labo04.gnss_perfil

import android.app.Application
import com.labo04.gnss_perfil.data.local.AppDatabase
import com.labo04.gnss_perfil.data.repository.GpsRepository
import com.labo04.gnss_perfil.data.session.SessionManager

class DemoDataApp : Application() {

    // La BD se crea una sola vez cuando se accede por primera vez
    val database by lazy { AppDatabase.getDatabase(this) }

    // El repositorio se construye sobre la misma instancia de la BD
    val gpsRepository by lazy {
        GpsRepository(database.gpsGoogleDao(), database.gpsSensorsDao())
    }

    // SessionManager también vive aquí para no duplicarlo en MainActivity
    val sessionManager by lazy { SessionManager(this) }
}
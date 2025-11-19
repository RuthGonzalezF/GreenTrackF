package com.example.greentrackf.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import com.example.greentrackf.data.UserData

// Instancia de DataStore
val Context.datastore: DataStore<Preferences> by preferencesDataStore(name = "preferencias_usuario")

class RepositorioUsuario(private val contexto: Context) {

    private val dataStore = contexto.datastore

    // Claves para DataStore (todas en español)
    private companion object {
        val CLAVE_NOMBRE = stringPreferencesKey("nombre")
        val CLAVE_NIVEL = intPreferencesKey("nivel")
        val CLAVE_EXPERIENCIA = intPreferencesKey("experiencia")
        val CLAVE_RACHA = intPreferencesKey("racha")
    }

    // Flujo de datos del usuario
    val flujoDatosUsuario: Flow<UserData> = dataStore.data.map { prefs ->
        UserData(
            nombre = prefs[CLAVE_NOMBRE] ?: "Usuario",
            nivel = prefs[CLAVE_NIVEL] ?: 1,
            xp= prefs[CLAVE_EXPERIENCIA] ?: 0,
            racha = prefs[CLAVE_RACHA] ?: 0
        )
    }

    // ---------------------------
    //   FUNCIONES PARA GUARDAR
    // ---------------------------

    suspend fun guardarNombre(nuevoNombre: String) {
        dataStore.edit { it[CLAVE_NOMBRE] = nuevoNombre }
    }

    suspend fun guardarNivel(nuevoNivel: Int) {
        dataStore.edit { it[CLAVE_NIVEL] = nuevoNivel }
    }

    suspend fun guardarExperiencia(nuevaExp: Int) {
        dataStore.edit { it[CLAVE_EXPERIENCIA] = nuevaExp }
    }

    suspend fun guardarRacha(nuevaRacha: Int) {
        dataStore.edit { it[CLAVE_RACHA] = nuevaRacha }
    }
}

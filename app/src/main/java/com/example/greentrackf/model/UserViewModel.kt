package com.example.greentrackf.model

import android.app.Application
import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.CreationExtras
import com.example.greentrackf.data.UserData
import com.example.greentrackf.data.RepositorioUsuario
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

// Modelo para una meta semanal
data class Meta(val texto: String, var completada: Boolean = false)

class VistaModeloUsuario(application: Application) : AndroidViewModel(application) {

    // Repositorio encargado de DataStore
    private val repositorio = RepositorioUsuario(application)

    // Flujo de datos que observa la UI
    val datosUsuario: StateFlow<UserData> = repositorio.flujoDatosUsuario.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = UserData()
    )

    // ---------------------------------
    //        METAS SEMANALES
    // ---------------------------------
    // Se convierte la lista en una lista observable por Compose
    val metas = mutableStateListOf(
        Meta("Reduce el consumo de plástico de un solo uso."),
        Meta("Separa tus residuos para reciclar."),
        Meta("Ahorra 20 litros de agua al día."),
        Meta("Desconecta los aparatos que no uses.")
    )

    fun alternarMeta(meta: Meta) {
        // No se guarda en DataStore, solo suma XP
        if (!meta.completada) {
            agregarExperiencia(5)
        }
        // Se busca la meta en la lista y se actualiza su estado
        val index = metas.indexOf(meta)
        if (index != -1) {
            metas[index] = meta.copy(completada = !meta.completada)
        }
    }

    // ---------------------------------
    //     Cambiar nombre del usuario
    // ---------------------------------
    fun actualizarNombre(nuevoNombre: String) {
        viewModelScope.launch {
            repositorio.guardarNombre(nuevoNombre)
        }
    }

    // ---------------------------------
    //       Manejar la racha Eco
    // ---------------------------------
    fun aumentarRachaEco() {
        val rachaActual = datosUsuario.value.xp
        val nuevaRacha = rachaActual + 1

        viewModelScope.launch {
            repositorio.guardarRacha(nuevaRacha)
            agregarExperiencia(10)
        }
    }

    // ---------------------------------
    //        Añadir XP y subir nivel
    // ---------------------------------
    private fun agregarExperiencia(puntos: Int) {
        val xpActual = datosUsuario.value.xp + puntos
        val nivelActual = datosUsuario.value.nivel

        // Cada 50 XP → sube de nivel
        val nuevoNivel = nivelActual + xpActual / 50
        val nuevaXP = xpActual % 50

        viewModelScope.launch {
            repositorio.guardarExperiencia(nuevaXP)
            repositorio.guardarNivel(nuevoNivel)
        }
    }

    // ---------------------------------
    //              Factory
    // ---------------------------------
    companion object {
        val Fabrica = object : ViewModelProvider.Factory {
            override fun <T : ViewModel> create(
                modelClass: Class<T>,
                extras: CreationExtras
            ): T {
                val aplicacion = checkNotNull(
                    extras[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY]
                )
                return VistaModeloUsuario(aplicacion) as T
            }
        }
    }
}

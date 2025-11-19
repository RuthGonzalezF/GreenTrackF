package com.example.greentrackf.model

import androidx.annotation.DrawableRes
import androidx.compose.material.icons.Icons
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.greentrackf.R

sealed class ElementoNavegacion(
    val ruta: String,
    val titulo: String,
    val iconoVector: ImageVector? = null,
    @DrawableRes val iconoDrawable: Int? = null
) {

    object Inicio : ElementoNavegacion(ruta = "inicio", titulo = "Inicio", iconoDrawable = R.drawable.house)
    object Agua : ElementoNavegacion(ruta = "agua", titulo = "Agua", iconoDrawable = R.drawable.agua)
    object Electricidad : ElementoNavegacion(ruta = "electricidad", titulo = "Electricidad", iconoDrawable = R.drawable.electro)
    object Termo : ElementoNavegacion(ruta = "termo", titulo = "Termo", iconoDrawable = R.drawable.termo)
    object Perfil : ElementoNavegacion(ruta = "perfil", titulo = "Perfil", iconoDrawable = R.drawable.perfil)
}
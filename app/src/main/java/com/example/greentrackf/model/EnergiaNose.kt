package com.example.greentrackf.model

import androidx.annotation.DrawableRes
import com.example.greentrackf.R

data class InfoEnergia(
    val id: Int,
    val titulo: String,
    val descripcion: String,
    @DrawableRes val imagen: Int
)

val listaEnergia = listOf(
    InfoEnergia(
        id = 1,
        titulo = "Energía Eólica",
        descripcion = "Descubre cómo el viento se convierte en electricidad.",
        imagen = R.drawable.eolica
    ),
    InfoEnergia(
        id = 2,
        titulo = "Energía Solar",
        descripcion = "El poder del sol en tu hogar.",
        imagen = R.drawable.solar
    ),
    InfoEnergia(
        id = 3,
        titulo = "Energía Hidroeléctrica",
        descripcion = "Aprovecha la fuerza del agua.",
        imagen = R.drawable.hidroelectrica
    ),
    InfoEnergia(
        id = 4,
        titulo = "Energia Marina",
        descripcion = "Energia proveniente del oceano",
        imagen = R.drawable.emarina
    ),
    InfoEnergia(
        id = 5,
        titulo = "Energía Geotermica",
        descripcion = "Energia del interior de la tierra",
        imagen = R.drawable.geotermina
    ),
    InfoEnergia(
        id = 6,
        titulo = "Energía Biomasa",
        descripcion = "Energia a partir de desechos biodegradables",
        imagen = R.drawable.biomasa

    )
)


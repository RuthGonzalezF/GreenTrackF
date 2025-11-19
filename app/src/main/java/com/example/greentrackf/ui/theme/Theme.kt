package com.example.greentrackf.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val ColorClaroUniversal = Color(0xFFF8F8F8)

private val TemaVerdeClaro = lightColorScheme(
    primary = VerdePrimario,
    secondary = VerdeSecundario,
    background = VerdeFondo
)

private val TemaAzulClaro = lightColorScheme(
    primary = AzulPrimario,
    secondary = AzulSecundario,
    background = AzulFondo
)

private val TemaAmarilloClaro = lightColorScheme(
    primary = AmarilloPrimario,
    secondary = AmarilloSecundario,
    background = AmarilloFondo
)

private val TemaNaranjaClaro = lightColorScheme(
    primary = NaranjaPrimario,
    secondary = NaranjaSecundario,
    background = NaranjaFondo
)

private val TemaPerfilClaro = lightColorScheme(
    primary = PerfilPrimario,
    background = PerfilFondo
)

// --- TEMAS OSCUROS UNIFICADOS ---
private val TemaOscuro = darkColorScheme(
    primary = ColorClaroUniversal,
    background = FondoOscuro
)

// --- FUNCIÓN PRINCIPAL DEL TEMA ---
@Composable
fun TemaGreenTrack(
    tipo: String = "verde",
    oscuro: Boolean = isSystemInDarkTheme(),
    contenido: @Composable () -> Unit
) {
    val colores = if (oscuro) {
        TemaOscuro
    } else {
        when (tipo) {
            "azul" -> TemaAzulClaro
            "amarillo" -> TemaAmarilloClaro
            "naranja" -> TemaNaranjaClaro
            "perfil" -> TemaPerfilClaro
            else -> TemaVerdeClaro
        }
    }

    MaterialTheme(
        colorScheme = colores,
        typography = Tipografia,
        shapes = Formas,
        content = contenido
    )
}

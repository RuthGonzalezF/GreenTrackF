package com.example.greentrackf.ui.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.greentrackf.model.Meta
import com.example.greentrackf.model.VistaModeloUsuario
import com.example.greentrackf.model.InfoEnergia
import com.example.greentrackf.model.listaEnergia

@Composable
fun PantallaInicio(navController: NavController, vistaModeloUsuario: VistaModeloUsuario) {

    val datosUsuario by vistaModeloUsuario.datosUsuario.collectAsState()

    // Fondo con degradado
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFFE8F5E9), // Verde muy claro
                        Color(0xFFA5D6A7)  // Verde más oscuro
                    )
                )
            )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
                .verticalScroll(rememberScrollState())
        ) {
            Cabecera(nombre = datosUsuario.nombre)
            Spacer(modifier = Modifier.height(16.dp))

            // Se usa la lista de metas directamente desde el ViewModel.
            SeccionMetas(
                metas = vistaModeloUsuario.metas,
                onMetaChange = { vistaModeloUsuario.alternarMeta(it) }
            )
            Spacer(modifier = Modifier.height(16.dp))

            SeccionEnergias(navController)
        }
    }
}

@Composable
fun Cabecera(nombre: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = "¡Hola, $nombre!",
            style = MaterialTheme.typography.headlineMedium
        )

        IconButton(onClick = { }) {
            Icon(Icons.Filled.Notifications, contentDescription = "Notificaciones")
        }
    }
}

// ------------------------------------------------
//                  METAS SEMANALES
// ------------------------------------------------

@Composable
fun ItemMeta(meta: Meta, alCambiar: (Meta) -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { alCambiar(meta) }
            .padding(vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Checkbox(
            checked = meta.completada,
            onCheckedChange = { alCambiar(meta) }
        )

        Spacer(modifier = Modifier.width(16.dp))

        Text(text = meta.texto, style = MaterialTheme.typography.bodyLarge)
    }
}

// SeccionMetas ahora es un composable "tonto" que solo recibe datos.
@Composable
fun SeccionMetas(metas: List<Meta>, onMetaChange: (Meta) -> Unit) {
    Column {
        Text("Metas de la Semana", style = MaterialTheme.typography.titleLarge)
        Spacer(modifier = Modifier.height(8.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFF0F0F0)) // Color gris claro
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                metas.forEach { meta ->
                    ItemMeta(meta = meta, alCambiar = { onMetaChange(it) })
                }
            }
        }
    }
}

// ------------------------------------------------
//                  ENERGÍAS
// ------------------------------------------------

@Composable
fun SeccionEnergias(navController: NavController) {
    Column {
        Text("Aprende sobre Energías Renovables", style = MaterialTheme.typography.titleLarge)
        Spacer(modifier = Modifier.height(8.dp))

        listaEnergia.forEach { energia ->
            TarjetaEnergia(navController = navController, energia = energia)
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

// ------------------------------------------------
//               TARJETA DE ENERGÍA
// ------------------------------------------------

@Composable
fun TarjetaEnergia(navController: NavController, energia: InfoEnergia) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(300.dp),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFF0F0F0)) // Color gris claro
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.SpaceBetween
        ) {

            Image(
                painter = painterResource(id = energia.imagen),
                contentDescription = energia.titulo,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(150.dp),
                contentScale = ContentScale.Crop
            )

            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    energia.titulo,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = energia.descripcion,
                    style = MaterialTheme.typography.bodyMedium,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.End
            ) {
                Button(
                    onClick = { navController.navigate("detalleEnergia/${energia.id}") }
                ) {
                    Text("Explorar")
                }
            }
        }
    }
}

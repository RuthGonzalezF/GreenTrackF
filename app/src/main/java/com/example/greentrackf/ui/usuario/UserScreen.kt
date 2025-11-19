package com.example.greentrackf.ui.usuario

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.greentrackf.R
import com.example.greentrackf.model.VistaModeloUsuario


@Composable
fun PantallaPerfil(
    usuarioViewModel: VistaModeloUsuario
) {
    val datosUsuario by usuarioViewModel.datosUsuario.collectAsState()
    var editandoNombre by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        // Imagen simple
        Image(
            painter = painterResource(id = R.drawable.ic_launcher_foreground),
            contentDescription = "Foto del usuario",
            modifier = Modifier
                .size(120.dp)
                .clip(CircleShape)
                .border(2.dp, Color.Gray, CircleShape)
        )

        // Nombre editable
        Row(verticalAlignment = Alignment.CenterVertically) {
            if (editandoNombre) {
                TextField(
                    value = datosUsuario.nombre,
                    onValueChange = { usuarioViewModel.actualizarNombre(it) },
                    singleLine = true,
                    shape = RoundedCornerShape(8.dp) // <- Bordes redondeados
                )
            } else {
                Text(
                    text = datosUsuario.nombre,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            IconButton(onClick = { editandoNombre = !editandoNombre }) {
                Icon(Icons.Default.Edit, contentDescription = "Editar nombre")
            }
        }

        // Datos simples
        Text("Racha ecológica: ${datosUsuario.racha} días")
        Text("Nivel: ${datosUsuario.nivel}")
        Text("Experiencia: ${datosUsuario.xp}/50 XP")
    }
}

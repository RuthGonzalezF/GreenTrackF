package com.example.greentrackf.ui.clima

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.greentrackf.R
import com.example.greentrackf.ui.theme.TemaGreenTrack

@Composable
fun PantallaTermo() {

    var esFrio by remember { mutableStateOf(true) }

    val colorFondo by animateColorAsState(
        if (esFrio) Color(0xFFD1E9FA) else Color(0xFFFFE0B2),
        label = "colorFondo"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(colorFondo)
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {

        Text(
            "Termo-Regulación Sostenible",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(24.dp))

        SelectorAmbiente(
            esFrio = esFrio,
            alCambiar = { esFrio = it }
        )

        Spacer(modifier = Modifier.height(24.dp))

        if (esFrio) {
            SeccionFrio()
            Spacer(modifier = Modifier.height(24.dp))
            ChecklistFrio()
        } else {
            SeccionCalor()
            Spacer(modifier = Modifier.height(24.dp))
            ChecklistCalor()
        }
    }
}

@Composable
fun SelectorAmbiente(esFrio: Boolean, alCambiar: (Boolean) -> Unit) {

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(8.dp), // <- Bordes redondeados
        elevation = CardDefaults.cardElevation(4.dp)
    ) {

        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {

            // Frío
            Row(verticalAlignment = Alignment.CenterVertically) {

                Image(
                    painter = painterResource(id = R.drawable.frio),
                    contentDescription = "Frío",
                    modifier = Modifier.size(36.dp)
                )

                Spacer(modifier = Modifier.width(8.dp))

                Text(
                    "FRÍA",
                    fontWeight = if (esFrio) FontWeight.Bold else FontWeight.Normal,
                    color = if (esFrio) Color(0xFF0277BD) else Color.Gray
                )
            }

            Switch(
                checked = !esFrio,
                onCheckedChange = { alCambiar(!esFrio) },
                colors = SwitchDefaults.colors(
                    checkedThumbColor = Color(0xFFD32F2F),
                    uncheckedThumbColor = Color(0xFF0277BD)
                )
            )

            // Caliente
            Row(verticalAlignment = Alignment.CenterVertically) {

                Image(
                    painter = painterResource(id = R.drawable.calor),
                    contentDescription = "Calor",
                    modifier = Modifier.size(36.dp)
                )

                Spacer(modifier = Modifier.width(8.dp))

                Text(
                    "CALIENTE",
                    fontWeight = if (!esFrio) FontWeight.Bold else FontWeight.Normal,
                    color = if (!esFrio) Color(0xFFD32F2F) else Color.Gray
                )
            }
        }
    }
}

@Composable
fun SeccionFrio() {
    Column {

        Text("Consejos para el Frío", style = MaterialTheme.typography.titleLarge)
        Spacer(modifier = Modifier.height(16.dp))

        TarjetaTipTermo(
            icono = R.drawable.alfombra,
            descripcion = "Utiliza alfombras gruesas para mantener el calor dentro de la casa."
        )

        Spacer(modifier = Modifier.height(8.dp))

        TarjetaTipTermo(
            icono = R.drawable.ventana,
            descripcion = "Sella grietas en ventanas y puertas para evitar el ingreso de aire frío."
        )
    }
}

@Composable
fun SeccionCalor() {
    Column {

        Text("Consejos para el Calor", style = MaterialTheme.typography.titleLarge)
        Spacer(modifier = Modifier.height(16.dp))

        TarjetaTipTermo(
            icono = R.drawable.sombra,
            descripcion = "Cierra ventanas y persianas durante las horas de mayor sol."
        )

        Spacer(modifier = Modifier.height(8.dp))

        TarjetaTipTermo(
            icono = R.drawable.planta,
            descripcion = "Coloca plantas cerca de ventanas; ayudan a refrescar el ambiente."
        )
    }
}

@Composable
fun TarjetaTipTermo(icono: Int, descripcion: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(8.dp), // <- Bordes redondeados
        elevation = CardDefaults.cardElevation(2.dp)
    ) {

        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Image(
                painter = painterResource(id = icono),
                contentDescription = null,
                modifier = Modifier.size(40.dp)
            )

            Spacer(modifier = Modifier.width(16.dp))

            Text(
                text = descripcion,
                style = MaterialTheme.typography.bodyLarge
            )
        }
    }
}

@Composable
fun ChecklistFrio() {

    val items = listOf(
        "Revisar filtraciones en ventanas",
        "Tocar paredes en busca de zonas frías",
        "Verificar burletes",
        "Aislar puerta principal"
    )

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(8.dp), // <- Bordes redondeados
        elevation = CardDefaults.cardElevation(4.dp)
    ) {

        Column(modifier = Modifier.padding(16.dp)) {

            Text("Checklist para el Frío", style = MaterialTheme.typography.titleLarge)
            Spacer(modifier = Modifier.height(16.dp))

            items.forEach { item ->
                ItemChecklist(texto = item)
            }
        }
    }
}

@Composable
fun ChecklistCalor() {

    val items = listOf(
        "Mantén las luces apagadas",
        "Abre ventanas estratégicamente",
        "Desconecta aparatos que generen calor"
    )

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(8.dp), // <- Bordes redondeados
        elevation = CardDefaults.cardElevation(4.dp)
    ) {

        Column(modifier = Modifier.padding(16.dp)) {

            Text("Checklist para el Calor", style = MaterialTheme.typography.titleLarge)
            Spacer(modifier = Modifier.height(16.dp))

            items.forEach { item ->
                ItemChecklist(texto = item)
            }
        }
    }
}

@Composable
fun ItemChecklist(texto: String) {
    var marcado by remember { mutableStateOf(false) }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { marcado = !marcado }
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        Checkbox(checked = marcado, onCheckedChange = { marcado = it })
        Spacer(modifier = Modifier.width(14.dp))
        Text(texto, style = MaterialTheme.typography.bodyLarge)
    }
}

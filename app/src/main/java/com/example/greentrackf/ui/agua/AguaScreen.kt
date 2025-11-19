package com.example.greentrackf.ui.agua

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.greentrackf.R
import com.example.greentrackf.ui.theme.TemaGreenTrack

@Composable
fun PantallaAgua() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFFE3F2FD), // Azul muy claro
                        Color(0xFF90CAF9)  // Azul más oscuro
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
            Text("Ahorro de Agua", style = MaterialTheme.typography.headlineMedium)
            Spacer(modifier = Modifier.height(24.dp))

            MedidorMeta()
            Spacer(modifier = Modifier.height(24.dp))

            TipsAhorroAgua()
            Spacer(modifier = Modifier.height(24.dp))

            RetosActivos()
            Spacer(modifier = Modifier.height(24.dp))

            ConsejoDiario()
        }
    }
}

@Composable
fun MedidorMeta() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFF0F0F0))
    ) {
        Column(modifier = Modifier.padding(16.dp)) {

            Text(
                "Medidor de Meta",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                "Define una meta realista para tu hogar.",
                style = MaterialTheme.typography.bodyMedium
            )

            Spacer(modifier = Modifier.height(16.dp))

            LinearProgressIndicator(
                progress = 0.7f,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

@Composable
fun TipsAhorroAgua() {
    Column {
        Text("Tips de Ahorro", style = MaterialTheme.typography.titleLarge)
        Spacer(modifier = Modifier.height(16.dp))

        TarjetaTip(
            categoria = "Baño",
            icono = R.drawable.shower,  // PNG
            descripcion = "Cierra el grifo al lavarte los dientes (ahorro: 12 L)."
        )
        Spacer(modifier = Modifier.height(8.dp))

        TarjetaTip(
            categoria = "Cocina",
            icono = R.drawable.kitchen,
            descripcion = "Lava verduras en un recipiente (ahorro: 10 L)."
        )
        Spacer(modifier = Modifier.height(8.dp))

        TarjetaTip(
            categoria = "Jardín",
            icono = R.drawable.yard,
            descripcion = "Riega al amanecer o al atardecer (ahorro: 20 L)."
        )
    }
}

@Composable
fun TarjetaTip(categoria: String, icono: Int, descripcion: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(8.dp),
        elevation = CardDefaults.cardElevation(2.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFF0F0F0))
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(id = icono),
                contentDescription = categoria,
                modifier = Modifier.size(42.dp)
            )

            Spacer(modifier = Modifier.width(16.dp))

            Column {
                Text(
                    categoria,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Text(descripcion, style = MaterialTheme.typography.bodyLarge)
            }
        }
    }
}

@Composable
fun RetosActivos() {
    Column {
        Text("Retos Activos", style = MaterialTheme.typography.titleLarge)
        Spacer(modifier = Modifier.height(16.dp))

        TarjetaReto(
            textoReto = "No usar la manguera por 7 días",
            diasCompletados = 3,
            totalDias = 7
        )
    }
}

@Composable
fun TarjetaReto(textoReto: String, diasCompletados: Int, totalDias: Int) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFF0F0F0))
    ) {
        Column(modifier = Modifier.padding(16.dp)) {

            Text(textoReto, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(8.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {

                LinearProgressIndicator(
                    progress = diasCompletados.toFloat() / totalDias,
                    modifier = Modifier.weight(1f)
                )

                Spacer(modifier = Modifier.width(8.dp))

                Text("$diasCompletados / $totalDias días")
            }
        }
    }
}

@Composable
fun ConsejoDiario() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFE3F2FD)) // Un azul más claro para el consejo
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("💧 Consejo del Día", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(8.dp))
            Text("Reutiliza el agua de remojo para regar tus plantas.", style = MaterialTheme.typography.bodyLarge)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PantallaAguaPreview() {
    TemaGreenTrack {
        PantallaAgua()
    }
}



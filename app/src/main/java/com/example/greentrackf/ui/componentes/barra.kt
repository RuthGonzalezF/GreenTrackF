package com.example.greentrackf.ui.componentes

import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.currentBackStackEntryAsState
import com.example.greentrackf.model.ElementoNavegacion


@Composable
fun BarraNavegacionInferior(navController: NavController) {
    val elementos = listOf(
        ElementoNavegacion.Inicio,
        ElementoNavegacion.Agua,
        ElementoNavegacion.Electricidad,
        ElementoNavegacion.Termo,
        ElementoNavegacion.Perfil
    )

    val entradaBackStack by navController.currentBackStackEntryAsState()
    val rutaActual = entradaBackStack?.destination?.route

    NavigationBar(
        modifier = Modifier.height(150.dp),      // <- Altura correcta
        containerColor = Color(0xFFF3EDF7)   // <- Color de fondo correcto
    ) {
        elementos.forEach { item ->
            NavigationBarItem(
                selected = rutaActual == item.ruta,
                onClick = {
                    navController.navigate(item.ruta) {
                        popUpTo(navController.graph.findStartDestination().id) {
                            saveState = true
                        }
                        launchSingleTop = true
                        restoreState = true
                    }
                },
                icon = {
                     when {
                        item.iconoDrawable != null -> {
                            Icon(
                                painter = painterResource(id = item.iconoDrawable!!),
                                contentDescription = item.titulo,
                                modifier = Modifier.size(24.dp) // Tamaño de ícono estándar
                            )
                        }
                        item.iconoVector != null -> {
                            Icon(
                                imageVector = item.iconoVector,
                                contentDescription = item.titulo,
                                modifier = Modifier.size(24.dp) // Tamaño de ícono estándar
                            )
                        }
                    }
                },
                label = {
                    Text(
                        text = item.titulo,
                        fontSize = 12.sp // Tamaño de texto estándar
                    )
                },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = Color(0xFF3D1D7F),
                    selectedTextColor = Color(0xFF3D1D7F),
                    indicatorColor = Color(0xFFEADDFF),
                    unselectedIconColor = Color.Gray,
                    unselectedTextColor = Color.Gray
                )
            )
        }
    }
}

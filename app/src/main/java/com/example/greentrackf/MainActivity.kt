package com.example.greentrackf

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument
import com.example.greentrackf.model.VistaModeloUsuario
import com.example.greentrackf.ui.componentes.BarraNavegacionInferior
import com.example.greentrackf.ui.theme.TemaGreenTrack

// Pantallas
import com.example.greentrackf.ui.home.PantallaInicio
import com.example.greentrackf.ui.agua.PantallaAgua
import com.example.greentrackf.ui.enegia.ElectricitySavingScreen
import com.example.greentrackf.ui.clima.PantallaTermo
import com.example.greentrackf.ui.usuario.PantallaPerfil
import com.example.greentrackf.ui.detalle.PantallaDetalleEnergia

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()
        setContent { AppPrincipal() }
    }
}

@Composable
fun AppPrincipal() {

    val vistaModeloUsuario: VistaModeloUsuario = viewModel(factory = VistaModeloUsuario.Fabrica)

    val navController = rememberNavController()

    TemaGreenTrack {
        Scaffold(
            bottomBar = { BarraNavegacionInferior(navController) }
        ) { padding ->

            NavHost(
                navController = navController,
                startDestination = "inicio",
                modifier = Modifier.padding(padding)
            ) {

                composable("inicio") {
                    PantallaInicio(
                        navController = navController,
                        vistaModeloUsuario = vistaModeloUsuario
                    )
                }

                composable("agua") {
                    PantallaAgua()
                }

                composable("electricidad") {
                    ElectricitySavingScreen(
                        userViewModel = vistaModeloUsuario
                    )
                }

                composable("termo") {
                    PantallaTermo()
                }

                composable("perfil") {
                    PantallaPerfil(
                        usuarioViewModel = vistaModeloUsuario
                    )
                }

                composable(
                    route = "detalleEnergia/{tipo}",
                    arguments = listOf(navArgument("tipo") { type = NavType.StringType })
                ) { backStackEntry ->

                    val tipo = backStackEntry.arguments?.getString("tipo")

                    PantallaDetalleEnergia(
                        navController = navController,
                        energiaId = tipo
                    )
                }
            }
        }
    }
}

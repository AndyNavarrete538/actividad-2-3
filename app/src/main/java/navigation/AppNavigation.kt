
package navigation // <-- Adaptado a tu paquete

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import screen.RegistroScreen   // <-- Adaptado a tu paquete 'screen'
import screen.ResumenScreen     // <-- Adaptado a tu paquete 'screen'
import viewmodel.UsuarioViewModel // <-- Adaptado a tu paquete 'viewmodel'

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    // ViewModel compartido entre pantallas
    val usuarioViewModel: UsuarioViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = "registro"
    ) {
        composable("registro") {
            RegistroScreen(
                navController = navController,
                viewModel = usuarioViewModel
            )
        }

        composable("resumen") {
            ResumenScreen(
                navController = navController,
                viewModel = usuarioViewModel
            )
        }
    }
}

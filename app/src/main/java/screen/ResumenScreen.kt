package screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Lock // Import agregado
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector // Import agregado
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import viewmodel.UsuarioViewModel // Import adaptado a tu proyecto

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ResumenScreen(
    navController: NavController,
    viewModel: UsuarioViewModel
) {
    // 1. Cambiado de 'uiState' a 'estado' para coincidir con tu ViewModel
    val estado by viewModel.estado.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Resumen de Registro") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Filled.ArrowBack, "Volver")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // icono de Registro exitoso
            Icon(
                imageVector = Icons.Filled.CheckCircle,
                contentDescription = "Registro exitoso",
                modifier = Modifier
                    .size(80.dp)
                    .align(Alignment.CenterHorizontally),
                tint = MaterialTheme.colorScheme.primary
            )
            // Mensaje principal al registrarse exitosamente
            Text(
                text = "¡Registro Exitoso!",
                style = MaterialTheme.typography.headlineMedium,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )
            // Mensaje de datos ingresados
            Text(
                text = "Estos son los datos que ingresaste:",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(bottom = 8.dp)
            )

            Card(
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    DatoItem(
                        icono = Icons.Filled.Person,
                        etiqueta = "Nombre",
                        // 2. Cambiado de 'uiState.nombre' a 'estado.nombre'
                        valor = estado.nombre
                    )

                    HorizontalDivider()

                    DatoItem(
                        icono = Icons.Filled.Email,
                        etiqueta = "Correo",
                        valor = estado.correo
                    )

                    HorizontalDivider()

                    DatoItem(
                        icono = Icons.Filled.Home,
                        etiqueta = "Dirección",
                        valor = estado.direccion
                    )

                    HorizontalDivider()

                    DatoItem(
                        icono = Icons.Filled.Lock, // 3. Icono cambiado
                        etiqueta = "Contraseña",
                        valor = "•".repeat(estado.clave.length)
                    )

                    // 4. Dato "Términos" agregado (de la guía original)
                    HorizontalDivider()

                    DatoItem(
                        icono = Icons.Filled.CheckCircle,
                        etiqueta = "Términos",
                        valor = if (estado.aceptaTerminos) "Aceptados" else "No Aceptados"
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedButton(
                onClick = { navController.navigate("registro") {
                    popUpTo("registro") { inclusive = true }
                } },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Volver al inicio")
            }
        }
    }
}

@Composable
private fun DatoItem(
    icono: ImageVector, // Tipo de dato ajustado
    etiqueta: String,
    valor: String
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.fillMaxWidth()
    ) {
        Icon(
            imageVector = icono,
            contentDescription = etiqueta,
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier.size(24.dp)
        )
        Spacer(modifier = Modifier.width(16.dp))
        Column {
            Text(
                text = etiqueta,
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Text(
                text = valor,
                style = MaterialTheme.typography.bodyLarge
            )
        }
    }
}
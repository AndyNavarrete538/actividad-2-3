package com.example.guiaapp // O como se llame tu paquete principal

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge // Import agregado
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import navigation.AppNavigation // Import adaptado a tu estructura
import com.example.guiaapp.ui.theme.GuiaAppTheme // Import adaptado a tu tema

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 1. Agregamos esta línea
        enableEdgeToEdge()

        setContent {
            // 2. Usamos el tema de tu proyecto (GuiaAppTheme)
            GuiaAppTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    // 3. Llamamos a tu navegación
                    AppNavigation()
                }
            }
        }
    }
}

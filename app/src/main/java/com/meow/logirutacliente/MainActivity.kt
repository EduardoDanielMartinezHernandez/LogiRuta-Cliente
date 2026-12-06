package com.meow.logirutacliente

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                PantallaRastreo()
            }
        }
    }
}

@Composable
fun PantallaRastreo() {
    var guia by remember { mutableStateOf("") }
    var estado by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text("LogiRuta Cliente", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = guia,
            onValueChange = { guia = it },
            label = { Text("Número de guía") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(12.dp))

        Button(onClick = { estado = buscarPaquete(guia) }) {
            Text("Rastrear")
        }
        Spacer(modifier = Modifier.height(16.dp))

        Text(estado, style = MaterialTheme.typography.bodyLarge)
    }
}

// Datos de prueba
fun buscarPaquete(guia: String): String {
    return when (guia.trim()) {
        "" -> "Escribe un número de guía"
        "LR1001" -> "En camino a tu domicilio"
        "LR1002" -> "Entregado"
        "LR1003" -> "En el centro de distribución"
        else -> "No encontramos esa guía"
    }
}
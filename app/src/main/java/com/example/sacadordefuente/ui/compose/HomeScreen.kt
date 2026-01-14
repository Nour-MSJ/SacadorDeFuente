package com.example.sacadordefuente.ui.compose

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.sacadordefuente.model.repository.WebRepository
import com.example.sacadordefuente.ui.viewmodel.WebViewModel

@Composable
fun HomeScreen() {
    var url by remember { mutableStateOf("") }
    val context = LocalContext.current
    val repository = WebRepository(context)
    val viewModel: WebViewModel = viewModel(
        factory = object : ViewModelProvider.Factory {
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                return WebViewModel(repository) as T
            }
        }
    )
    val textoRespuesta by viewModel.respuesta.collectAsState()
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp),
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        OutlinedTextField(
            value = url,
            onValueChange = { url = it },
            label = { Text("Enlace") },
            modifier = Modifier.fillMaxWidth()
        )
        Button(onClick = {
            viewModel.sacarDatos(url)
        }) {
            Text("Buscar")
        }
        Text(text = textoRespuesta)
    }
}
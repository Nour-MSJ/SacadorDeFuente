package com.example.sacadordefuente.ui.viewmodel


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.sacadordefuente.model.repository.WebRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.*



class WebViewModel(private val repository: WebRepository) : ViewModel(){

    private val _textoRespuesta = MutableStateFlow("")
    val respuesta: StateFlow<String> = _textoRespuesta

    fun sacarDatos(enlace: String) {
        viewModelScope.launch {
            _textoRespuesta.value = "Cargando..."
            try {
                val resultado = repository.httpGet(enlace)
                _textoRespuesta.value = resultado

            } catch (e: Exception) {
                _textoRespuesta.value = "Error el link esta mal"
            }
        }
    }

}
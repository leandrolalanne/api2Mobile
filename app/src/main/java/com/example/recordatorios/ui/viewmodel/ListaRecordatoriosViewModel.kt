package com.example.recordatorios.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.recordatorios.data.RepositorioEnMemoria
import com.example.recordatorios.data.RepositorioRecordatorios
import com.example.recordatorios.ui.state.ListaUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.io.IOException

class ListaRecordatoriosViewModel(
    private val repositorio: RepositorioRecordatorios = RepositorioEnMemoria
) : ViewModel() {

    // Solo el ViewModel modifica el estado; la pantalla recibe la versión de solo lectura
    private val _uiState = MutableStateFlow<ListaUiState>(ListaUiState.Cargando)
    val uiState: StateFlow<ListaUiState> = _uiState.asStateFlow()

    init {
        cargarRecordatorios()
    }

    fun cargarRecordatorios() {
        _uiState.value = ListaUiState.Cargando
        viewModelScope.launch {
            _uiState.value = try {
                val recordatorios = repositorio.obtenerRecordatorios()
                if (recordatorios.isEmpty()) ListaUiState.Vacia else ListaUiState.ConDatos(recordatorios)
            } catch (e: IOException) {
                ListaUiState.Error("No se pudieron cargar los recordatorios. Revisá la conexión y volvé a intentar.")
            }
        }
    }

    fun reintentar() = cargarRecordatorios()

    fun simularVacio() {
        repositorio.vaciar()
        cargarRecordatorios()
    }

    fun simularErrorDeCarga() {
        repositorio.simularErrorDeCarga()
        cargarRecordatorios()
    }

    fun simularErrorAlGuardar() {
        repositorio.simularErrorAlGuardar()
    }

    fun restaurarDatos() {
        repositorio.restaurar()
        cargarRecordatorios()
    }
}

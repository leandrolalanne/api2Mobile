package com.example.recordatorios.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.recordatorios.data.RepositorioEnMemoria
import com.example.recordatorios.data.RepositorioRecordatorios
import com.example.recordatorios.ui.state.DetalleUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class DetalleRecordatorioViewModel(
    private val repositorio: RepositorioRecordatorios = RepositorioEnMemoria
) : ViewModel() {

    private val _uiState = MutableStateFlow<DetalleUiState>(DetalleUiState.Cargando)
    val uiState: StateFlow<DetalleUiState> = _uiState.asStateFlow()

    /** Busca el recordatorio con el id que llega por la navegación. */
    fun cargar(id: Int) {
        viewModelScope.launch {
            val recordatorio = repositorio.obtenerPorId(id)
            _uiState.value = if (recordatorio != null) {
                DetalleUiState.Encontrado(recordatorio)
            } else {
                DetalleUiState.NoEncontrado
            }
        }
    }
}

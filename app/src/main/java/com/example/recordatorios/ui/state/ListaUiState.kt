package com.example.recordatorios.ui.state

import com.example.recordatorios.domain.Recordatorio

/** La pantalla de listado está en uno solo de estos estados a la vez. */
sealed interface ListaUiState {
    object Cargando : ListaUiState
    object Vacia : ListaUiState
    data class ConDatos(val recordatorios: List<Recordatorio>) : ListaUiState
    data class Error(val mensaje: String) : ListaUiState
}

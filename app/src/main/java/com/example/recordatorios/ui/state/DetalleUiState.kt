package com.example.recordatorios.ui.state

import com.example.recordatorios.domain.Recordatorio

sealed interface DetalleUiState {
    object Cargando : DetalleUiState
    data class Encontrado(val recordatorio: Recordatorio) : DetalleUiState
    object NoEncontrado : DetalleUiState
}

package com.example.recordatorios.ui.state

import com.example.recordatorios.domain.Categoria
import com.example.recordatorios.domain.Prioridad
import com.example.recordatorios.validation.validarCategoria
import com.example.recordatorios.validation.validarDescripcion
import com.example.recordatorios.validation.validarPrioridad
import com.example.recordatorios.validation.validarTitulo

/** Estado del envío del formulario. Las opciones son excluyentes. */
sealed interface EstadoEnvio {
    object Editando : EstadoEnvio
    object Guardando : EstadoEnvio
    object Exito : EstadoEnvio
    data class Error(val mensaje: String) : EstadoEnvio
}

/** Inmutable: el ViewModel crea una copia nueva con copy() en cada cambio. */
data class FormularioUiState(
    val titulo: String = "",
    val descripcion: String = "",
    val categoria: Categoria? = null,
    val prioridad: Prioridad? = null,
    val categorias: List<Categoria> = emptyList(),
    val errorTitulo: String? = null,
    val errorDescripcion: String? = null,
    val errorCategoria: String? = null,
    val errorPrioridad: String? = null,
    val envio: EstadoEnvio = EstadoEnvio.Editando
) {
    val esValido: Boolean
        get() = validarTitulo(titulo) == null &&
            validarDescripcion(descripcion) == null &&
            validarCategoria(categoria, categorias) == null &&
            validarPrioridad(prioridad) == null
}

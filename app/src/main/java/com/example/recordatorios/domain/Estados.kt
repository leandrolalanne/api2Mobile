package com.example.recordatorios.domain

/** Sealed classes: el conjunto de opciones es cerrado y el when no necesita else. */

sealed class Prioridad(val nivel: Int) {
    object Alta : Prioridad(3)
    object Media : Prioridad(2)
    object Baja : Prioridad(1)
}

val prioridades = listOf(Prioridad.Alta, Prioridad.Media, Prioridad.Baja)

sealed class EstadoRecordatorio {
    object Pendiente : EstadoRecordatorio()
    object EnCurso : EstadoRecordatorio()
    object Completado : EstadoRecordatorio()
}

/** Estado de la pantalla: solo puede estar en uno a la vez. */
sealed class EstadoPantalla {
    object Cargando : EstadoPantalla()
    object Vacia : EstadoPantalla()
    data class ConDatos(val recordatorios: List<Recordatorio>) : EstadoPantalla()
    data class Error(val mensaje: String) : EstadoPantalla()
}

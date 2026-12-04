package com.example.recordatorios.data

import com.example.recordatorios.domain.Categoria
import com.example.recordatorios.domain.Recordatorio

/**
 * Operaciones que tiene que ofrecer cualquier fuente de datos.
 * Los ViewModels dependen de esta interfaz, así más adelante se puede cambiar
 * la implementación en memoria por una base de datos sin tocar las pantallas.
 */
interface RepositorioRecordatorios {
    suspend fun obtenerRecordatorios(): List<Recordatorio>
    suspend fun obtenerPorId(id: Int): Recordatorio?
    suspend fun guardar(recordatorio: Recordatorio)
    fun obtenerProximoId(): Int
    fun obtenerCategorias(): List<Categoria>

    // Para probar los estados de la interfaz sin base de datos ni servidor
    fun vaciar()
    fun restaurar()
    fun simularErrorDeCarga()
    fun simularErrorAlGuardar()
}

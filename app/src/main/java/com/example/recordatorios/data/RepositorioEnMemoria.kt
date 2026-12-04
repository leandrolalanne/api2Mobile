package com.example.recordatorios.data

import com.example.recordatorios.domain.Categoria
import com.example.recordatorios.domain.Recordatorio
import kotlinx.coroutines.delay
import java.io.IOException

private const val DEMORA_MS = 1000L

/** Guarda los recordatorios en memoria. Las demoras simulan una operación lenta. */
object RepositorioEnMemoria : RepositorioRecordatorios {

    private val recordatorios = DatosSimulados.recordatorios.toMutableList()

    // Cada error simulado afecta solo a la próxima operación, así se puede probar el reintento
    private var fallarProximaCarga = false
    private var fallarProximoGuardado = false

    override suspend fun obtenerRecordatorios(): List<Recordatorio> {
        delay(DEMORA_MS)
        if (fallarProximaCarga) {
            fallarProximaCarga = false
            throw IOException("Error de conexión simulado")
        }
        return recordatorios.toList()
    }

    override suspend fun obtenerPorId(id: Int): Recordatorio? {
        delay(DEMORA_MS / 2)
        return recordatorios.find { it.id == id }
    }

    override suspend fun guardar(recordatorio: Recordatorio) {
        delay(DEMORA_MS)
        if (fallarProximoGuardado) {
            fallarProximoGuardado = false
            throw IOException("Error al guardar simulado")
        }
        recordatorios.add(recordatorio)
    }

    override fun obtenerProximoId(): Int = (recordatorios.maxOfOrNull { it.id } ?: 0) + 1

    override fun obtenerCategorias(): List<Categoria> = DatosSimulados.categorias

    override fun vaciar() {
        recordatorios.clear()
    }

    override fun restaurar() {
        recordatorios.clear()
        recordatorios.addAll(DatosSimulados.recordatorios)
        fallarProximaCarga = false
        fallarProximoGuardado = false
    }

    override fun simularErrorDeCarga() {
        fallarProximaCarga = true
    }

    override fun simularErrorAlGuardar() {
        fallarProximoGuardado = true
    }
}

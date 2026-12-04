package com.example.recordatorios.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.recordatorios.R
import com.example.recordatorios.data.DatosSimulados
import com.example.recordatorios.domain.EstadoPantalla
import com.example.recordatorios.domain.Prioridad
import com.example.recordatorios.domain.Recordatorio
import com.example.recordatorios.domain.categoriasSinRepetir
import com.example.recordatorios.domain.filtrarPorPrioridad
import com.example.recordatorios.domain.ordenarPorPrioridad
import com.example.recordatorios.domain.pendientes
import com.example.recordatorios.ui.components.EtiquetaCategoria
import com.example.recordatorios.ui.components.TarjetaRecordatorio
import com.example.recordatorios.ui.theme.RecordatoriosTheme
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RecordatoriosScreen() {
    var estado by remember { mutableStateOf<EstadoPantalla>(EstadoPantalla.Cargando) }

    // Simula una carga corta para que se vea el estado Cargando
    LaunchedEffect(Unit) {
        delay(500)
        val lista = DatosSimulados.recordatorios
        estado = if (lista.isEmpty()) EstadoPantalla.Vacia else EstadoPantalla.ConDatos(lista)
    }

    Scaffold(
        topBar = { TopAppBar(title = { Text(stringResource(R.string.app_name)) }) }
    ) { padding ->
        ContenidoRecordatorios(estado, Modifier.padding(padding))
    }
}

/** Dibuja cada estado de la pantalla. */
@Composable
fun ContenidoRecordatorios(estado: EstadoPantalla, modifier: Modifier = Modifier) {
    Box(modifier = modifier.fillMaxSize()) {
        when (estado) {
            EstadoPantalla.Cargando ->
                CircularProgressIndicator(Modifier.align(Alignment.Center))

            EstadoPantalla.Vacia ->
                Text(stringResource(R.string.lista_vacia), Modifier.align(Alignment.Center))

            is EstadoPantalla.Error ->
                Text(
                    estado.mensaje,
                    Modifier.align(Alignment.Center),
                    color = MaterialTheme.colorScheme.error
                )

            is EstadoPantalla.ConDatos -> ListaRecordatorios(estado.recordatorios)
        }
    }
}

@Composable
private fun ListaRecordatorios(recordatorios: List<Recordatorio>) {
    // rememberSaveable: el filtro no se pierde al girar la pantalla
    var soloPendientes by rememberSaveable { mutableStateOf(false) }

    val pendientes = pendientes(recordatorios)
    val visibles = ordenarPorPrioridad(if (soloPendientes) pendientes else recordatorios)

    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = stringResource(
                        R.string.resumen,
                        recordatorios.size,
                        pendientes.size,
                        filtrarPorPrioridad(recordatorios, Prioridad.Alta).size
                    ),
                    style = MaterialTheme.typography.bodyMedium
                )
                Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    categoriasSinRepetir(recordatorios).forEach { EtiquetaCategoria(it) }
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Switch(checked = soloPendientes, onCheckedChange = { soloPendientes = it })
                    Text(stringResource(R.string.solo_pendientes), Modifier.padding(start = 8.dp))
                }
            }
        }
        if (visibles.isEmpty()) {
            item { Text(stringResource(R.string.sin_pendientes)) }
        }
        items(visibles, key = { it.id }) { recordatorio ->
            TarjetaRecordatorio(recordatorio, onClick = {})
        }
    }
}

@Preview(showBackground = true, name = "Con datos")
@Composable
private fun ConDatosPreview() {
    RecordatoriosTheme {
        ContenidoRecordatorios(EstadoPantalla.ConDatos(DatosSimulados.recordatorios))
    }
}

@Preview(showBackground = true, name = "Cargando")
@Composable
private fun CargandoPreview() {
    RecordatoriosTheme {
        ContenidoRecordatorios(EstadoPantalla.Cargando)
    }
}

@Preview(showBackground = true, name = "Error")
@Composable
private fun ErrorPreview() {
    RecordatoriosTheme {
        ContenidoRecordatorios(EstadoPantalla.Error("No se pudieron cargar los recordatorios"))
    }
}

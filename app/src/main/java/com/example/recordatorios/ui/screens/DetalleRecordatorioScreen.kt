package com.example.recordatorios.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.recordatorios.R
import com.example.recordatorios.data.DatosSimulados
import com.example.recordatorios.domain.Recordatorio
import com.example.recordatorios.domain.estaVencido
import com.example.recordatorios.domain.fechaTexto
import com.example.recordatorios.domain.texto
import com.example.recordatorios.ui.components.MensajeEstado
import com.example.recordatorios.ui.state.DetalleUiState
import com.example.recordatorios.ui.theme.RecordatoriosTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetalleRecordatorioScreen(
    uiState: DetalleUiState,
    onVolver: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.titulo_detalle)) },
                navigationIcon = {
                    IconButton(onClick = onVolver) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = stringResource(R.string.volver))
                    }
                }
            )
        }
    ) { innerPadding ->
        val modifier = Modifier.padding(innerPadding)
        when (uiState) {
            DetalleUiState.Cargando ->
                MensajeEstado(stringResource(R.string.cargando_recordatorio), modifier, cargando = true)

            DetalleUiState.NoEncontrado ->
                MensajeEstado(
                    stringResource(R.string.no_encontrado),
                    modifier,
                    textoBoton = stringResource(R.string.volver),
                    onBotonClick = onVolver
                )

            is DetalleUiState.Encontrado ->
                DetalleRecordatorio(uiState.recordatorio, modifier)
        }
    }
}

@Composable
private fun DetalleRecordatorio(recordatorio: Recordatorio, modifier: Modifier = Modifier) {
    val sinDato = stringResource(R.string.sin_dato)
    val fecha = recordatorio.fechaTexto()?.let {
        if (recordatorio.estaVencido()) stringResource(R.string.fecha_vencida, it) else it
    }

    Column(
        modifier = modifier
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Card(Modifier.fillMaxWidth()) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(recordatorio.titulo, style = MaterialTheme.typography.headlineSmall)
                HorizontalDivider()
                Dato(stringResource(R.string.dato_descripcion), recordatorio.descripcion ?: sinDato)
                Dato(stringResource(R.string.campo_categoria), recordatorio.categoria.nombre)
                Dato(stringResource(R.string.campo_prioridad), recordatorio.prioridad.texto())
                Dato(stringResource(R.string.dato_estado), recordatorio.estado.texto())
                Dato(stringResource(R.string.dato_fecha_limite), fecha ?: sinDato)
                Dato(stringResource(R.string.dato_ubicacion), recordatorio.ubicacion?.descripcion ?: sinDato)
                Dato(
                    stringResource(R.string.dato_sincronizado),
                    stringResource(if (recordatorio.sincronizado) R.string.si else R.string.no)
                )
                Dato(stringResource(R.string.dato_id), recordatorio.id.toString())
            }
        }
    }
}

@Composable
private fun Dato(etiqueta: String, valor: String) {
    Column {
        Text(etiqueta, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.secondary)
        Text(valor, style = MaterialTheme.typography.bodyLarge)
    }
}

@Preview(showBackground = true)
@Composable
private fun DetallePreview() {
    RecordatoriosTheme {
        DetalleRecordatorioScreen(DetalleUiState.Encontrado(DatosSimulados.recordatorios[1]), onVolver = {})
    }
}

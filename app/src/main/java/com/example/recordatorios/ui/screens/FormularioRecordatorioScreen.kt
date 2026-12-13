package com.example.recordatorios.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.recordatorios.R
import com.example.recordatorios.data.DatosSimulados
import com.example.recordatorios.domain.Categoria
import com.example.recordatorios.domain.Prioridad
import com.example.recordatorios.ui.components.CampoTexto
import com.example.recordatorios.ui.components.SelectorCategoria
import com.example.recordatorios.ui.components.SelectorPrioridad
import com.example.recordatorios.ui.state.EstadoEnvio
import com.example.recordatorios.ui.state.FormularioUiState
import com.example.recordatorios.ui.theme.RecordatoriosTheme
import com.example.recordatorios.validation.MAX_CARACTERES_DESCRIPCION

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FormularioRecordatorioScreen(
    uiState: FormularioUiState,
    onTituloChange: (String) -> Unit,
    onDescripcionChange: (String) -> Unit,
    onCategoriaChange: (Categoria) -> Unit,
    onPrioridadChange: (Prioridad) -> Unit,
    onGuardar: () -> Unit,
    onCancelar: () -> Unit
) {
    val envio = uiState.envio
    val guardando = envio == EstadoEnvio.Guardando

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.nuevo_recordatorio)) },
                navigationIcon = {
                    IconButton(onClick = onCancelar) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = stringResource(R.string.volver))
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            CampoTexto(
                valor = uiState.titulo,
                onValorChange = onTituloChange,
                etiqueta = stringResource(R.string.campo_titulo),
                mensajeError = uiState.errorTitulo
            )
            CampoTexto(
                valor = uiState.descripcion,
                onValorChange = onDescripcionChange,
                etiqueta = stringResource(R.string.campo_descripcion),
                mensajeError = uiState.errorDescripcion,
                ayuda = stringResource(R.string.contador, uiState.descripcion.length, MAX_CARACTERES_DESCRIPCION),
                singleLine = false
            )
            SelectorCategoria(
                seleccionada = uiState.categoria,
                opciones = uiState.categorias,
                onCategoriaChange = onCategoriaChange,
                mensajeError = uiState.errorCategoria
            )
            SelectorPrioridad(
                seleccionada = uiState.prioridad,
                onPrioridadChange = onPrioridadChange,
                mensajeError = uiState.errorPrioridad
            )

            if (envio is EstadoEnvio.Error) {
                Text(envio.mensaje, color = MaterialTheme.colorScheme.error)
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp, Alignment.End)
            ) {
                OutlinedButton(onClick = onCancelar, enabled = !guardando) {
                    Text(stringResource(R.string.cancelar))
                }
                // Deshabilitado si el formulario es inválido o si ya se está guardando
                Button(onClick = onGuardar, enabled = uiState.esValido && !guardando) {
                    if (guardando) {
                        CircularProgressIndicator(Modifier.size(18.dp), strokeWidth = 2.dp)
                        Text(stringResource(R.string.guardando), Modifier.padding(start = 8.dp))
                    } else {
                        Text(stringResource(R.string.guardar))
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true, name = "Formulario con errores")
@Composable
private fun FormularioPreview() {
    RecordatoriosTheme {
        FormularioRecordatorioScreen(
            uiState = FormularioUiState(
                titulo = "Ir",
                categorias = DatosSimulados.categorias,
                errorTitulo = "El título necesita al menos 4 caracteres"
            ),
            onTituloChange = {},
            onDescripcionChange = {},
            onCategoriaChange = {},
            onPrioridadChange = {},
            onGuardar = {},
            onCancelar = {}
        )
    }
}

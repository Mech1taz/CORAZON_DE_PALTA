package com.example.labx.ui.screen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.labx.data.local.entity.CarritoItemEntity
import com.example.labx.ui.viewmodel.CarritoUiState
import com.example.labx.ui.viewmodel.CarritoViewModel

/**
 * Pantalla del Carrito de Compras.
 * Muestra los items, el total y el botón de pago.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CarritoScreen(
    viewModel: CarritoViewModel,
    onVolverClick: () -> Unit,
    onPagoExitoso: () -> Unit,
    onProductoClick: (Int) -> Unit
) {
    // Observamos el estado (items, total, errores, etc.) desde el ViewModel
    val uiState by viewModel.uiState.collectAsState()

    // Efecto para manejar la navegación DESPUÉS de un pago exitoso
    LaunchedEffect(uiState.pagoExitoso) {
        if (uiState.pagoExitoso) {
            viewModel.resetearEstadoPago()
            onPagoExitoso()
        }
    }

    // Efecto para mostrar el Snackbar si hay un error (ej. "Stock insuficiente")
    val snackbarHostState = remember { SnackbarHostState() }
    LaunchedEffect(uiState.mensajeError) {
        uiState.mensajeError?.let {
            snackbarHostState.showSnackbar(
                message = it,
                duration = SnackbarDuration.Short
            )
            viewModel.limpiarMensajeError()
        }
    }

    Scaffold(
        // Fondo BLANCO SÓLIDO
        containerColor = MaterialTheme.colorScheme.background,

        snackbarHost = { SnackbarHost(snackbarHostState) },

        topBar = {
            TopAppBar(
                title = { Text("Mi Carrito") },
                navigationIcon = {
                    IconButton(onClick = onVolverClick) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "Volver")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        },

        bottomBar = {
            if (uiState.items.isNotEmpty()) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surface
                    ),
                    elevation = CardDefaults.cardElevation(8.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp)
                    ) {
                        // Fila del Total
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "TOTAL:",
                                fontSize = 20.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "$ ${uiState.total.toInt()}",
                                fontSize = 24.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        // Botón de Pagar
                        Button(
                            onClick = {
                                viewModel.procesarPago()
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(56.dp)
                        ) {
                            // 🟢 SOLUCIÓN: FORZAMOS EL COLOR A BLANCO 🟢
                            Text(
                                "PROCEDER AL PAGO",
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White // <-- Esto lo hará visible
                            )
                        }
                    }
                }
            }
        }
    ) { paddingValues ->

        if (uiState.items.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .padding(16.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Tu carrito está vacío",
                    fontSize = 18.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        } else {
            // Lista de items en el carrito
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                contentPadding = PaddingValues(bottom = 120.dp, top = 16.dp, start = 16.dp, end = 16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(uiState.items, key = { it.productoId }) { item ->
                    CarritoItemCard(
                        item = item,
                        onProductoClick = { onProductoClick(item.productoId) }
                    )
                }
            }
        }
    }
}

/**
 * Tarjeta individual para un item en el CarritoScreen.
 */
@Composable
private fun CarritoItemCard(
    item: CarritoItemEntity,
    onProductoClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onProductoClick() },
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = item.nombreProducto,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Cantidad: ${item.cantidad}",
                    fontSize = 14.sp
                )
            }
            Text(
                text = "$ ${item.precioTotal.toInt()}",
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium,
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}
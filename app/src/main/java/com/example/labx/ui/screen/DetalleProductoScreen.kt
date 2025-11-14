package com.example.labx.ui.screen

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.labx.R
import com.example.labx.data.repository.CarritoRepository
import com.example.labx.data.repository.ProductoRepositoryImpl
import com.example.labx.domain.model.Producto
import com.example.labx.domain.toCartItemEntity
import com.example.labx.domain.toDomainModel
import kotlinx.coroutines.launch

/**
 * Pantalla de Detalle de Producto
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetalleProductoScreen(
    productoId: Int,
    productoRepository: ProductoRepositoryImpl,
    carritoRepository: CarritoRepository,
    onVolverClick: () -> Unit
) {
    var producto by remember { mutableStateOf<Producto?>(null) }
    var estaCargando by remember { mutableStateOf(true) }
    var cantidad by remember { mutableStateOf(1) }

    val scope = rememberCoroutineScope()
    val context = LocalContext.current

    // Cargar el producto desde la base de datos
    LaunchedEffect(key1 = productoId) {
        estaCargando = true
        val productoEntity = productoRepository.obtenerProductoPorId(productoId)
        producto = productoEntity?.toDomainModel()
        estaCargando = false
    }

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,

        topBar = {
            TopAppBar(
                title = { Text("Detalle del Producto") },
                navigationIcon = {
                    IconButton(onClick = onVolverClick) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Volver"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        },
        bottomBar = {
            val currentProduct = producto

            if (currentProduct != null && !estaCargando) {
                BottomAppBar(
                    containerColor = MaterialTheme.colorScheme.surface,
                    tonalElevation = 8.dp
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            IconButton(
                                onClick = { if (cantidad > 1) cantidad-- },
                                enabled = cantidad > 1
                            ) {
                                Text("-", fontSize = 24.sp)
                            }
                            Text(
                                "$cantidad",
                                fontSize = 20.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 16.dp)
                            )
                            IconButton(
                                onClick = { if (cantidad < currentProduct.stock) cantidad++ },
                                enabled = cantidad < currentProduct.stock
                            ) {
                                Text("+", fontSize = 24.sp)
                            }
                        }

                        // Botón Agregar al Carrito
                        Button(
                            onClick = {
                                scope.launch {
                                    try {
                                        val itemParaCarrito = currentProduct.toCartItemEntity(cantidad)
                                        val itemExistente = carritoRepository.obtenerItemPorProductoId(currentProduct.id)

                                        // 🟢 3. Lógica de agregar/actualizar 🟢
                                        if(itemExistente != null) {
                                            val nuevaCantidad = itemExistente.cantidad + cantidad
                                            val itemActualizado = itemExistente.copy(
                                                cantidad = nuevaCantidad,
                                                precioTotal = currentProduct.precio * nuevaCantidad
                                            )
                                            carritoRepository.insertarItem(itemActualizado)
                                        } else {
                                            carritoRepository.insertarItem(itemParaCarrito)
                                        }

                                        Toast.makeText(context, "${currentProduct.nombre} agregado al carrito", Toast.LENGTH_SHORT).show()
                                        onVolverClick() // Volver a la tienda

                                    } catch (e: Exception) {
                                        Toast.makeText(context, "Error: ${e.message}", Toast.LENGTH_SHORT).show()
                                    }
                                }
                            }
                        ) {
                            Text("Agregar ($ ${ (currentProduct.precio * cantidad).toInt() })")
                        }
                    }
                }
            }
        }
    ) { paddingValues ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            if (estaCargando) {
                CircularProgressIndicator(modifier = Modifier.padding(top = 64.dp))
            } else if (producto == null) {
                Text(
                    "Producto no encontrado",
                    modifier = Modifier.padding(top = 64.dp),
                    fontSize = 18.sp
                )
            } else {
                val productDetails = producto!!

                // Imagen
                val imageResId = remember(productDetails.imagenUrl) {
                    context.resources.getIdentifier(
                        productDetails.imagenUrl,
                        "drawable",
                        context.packageName
                    ).let { if (it == 0) R.drawable.frutas_y_verduras else it } // Fallback
                }
                Image(
                    painter = painterResource(id = imageResId),
                    contentDescription = productDetails.nombre,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(300.dp),
                    contentScale = ContentScale.Crop
                )

                // Detalles
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(24.dp),
                    horizontalAlignment = Alignment.Start
                ) {
                    Text(
                        text = productDetails.nombre,
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "$ ${productDetails.precio.toInt()}",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Medium,
                        color = MaterialTheme.colorScheme.primary
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                        text = "Disponibles: ${productDetails.stock} unidades",
                        fontSize = 16.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    Divider(modifier = Modifier.padding(vertical = 24.dp))

                    Text(
                        text = "Descripción",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = productDetails.descripcion,
                        fontSize = 16.sp,
                        lineHeight = 24.sp
                    )
                }
            }
        }
    }
}
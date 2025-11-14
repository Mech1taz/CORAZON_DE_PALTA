package com.example.labx.ui.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement // 🟢 AÑADIDO
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.PersonAdd // 🟢 AÑADIDO
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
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
import com.example.labx.data.local.entity.ProductoEntity
import com.example.labx.data.repository.CarritoRepository
import com.example.labx.data.repository.ProductoRepositoryImpl
import com.example.labx.domain.toDomainModel
import com.example.labx.domain.model.Producto
import kotlinx.coroutines.flow.map

/**
 * Pantalla principal (Tienda)
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    productoRepository: ProductoRepositoryImpl,
    carritoRepository: CarritoRepository,
    estaLogueado: Boolean, // Nuevo parámetro de sesión
    onProductoClick: (Int) -> Unit,
    onCarritoClick: () -> Unit,
    onLoginClick: () -> Unit, // Reemplaza onRegistroClick
    onPerfilClick: () -> Unit, // Nuevo para ir al perfil
    onVolverPortada: () -> Unit,
    modifier: Modifier = Modifier
) {
    // Conversión manual de Entity a Model (para evitar errores de mapeo)
    val productos by productoRepository.obtenerProductos()
        .map { listaDeEntities ->
            listaDeEntities.map { entity ->
                Producto(
                    id = entity.id,
                    nombre = entity.nombre,
                    descripcion = entity.descripcion,
                    precio = entity.precio,
                    imagenUrl = entity.imagenUrl,
                    categoria = entity.categoria,
                    stock = entity.stock
                )
            }
        }
        .collectAsState(initial = emptyList())

    Scaffold(
        // Fondo blanco sólido para que no se vea el fondo de frutas
        containerColor = MaterialTheme.colorScheme.background,

        topBar = {
            TopAppBar(
                title = { Text("Corazón de Palta") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary,
                    navigationIconContentColor = MaterialTheme.colorScheme.onPrimary,
                    actionIconContentColor = MaterialTheme.colorScheme.onPrimary
                ),
                navigationIcon = {
                    IconButton(onClick = onVolverPortada) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "Volver a Portada")
                    }
                },
                actions = {
                    // LÓGICA DE BOTONES DINÁMICA
                    if (estaLogueado) {
                        // Muestra el perfil si está logueado
                        IconButton(onClick = onPerfilClick) {
                            Icon(Icons.Filled.Person, "Perfil")
                        }
                    } else {
                        // Muestra el login si no está logueado
                        IconButton(onClick = onLoginClick) {
                            Icon(Icons.Filled.PersonAdd, "Iniciar Sesión") // Ícono PersonAdd es más claro
                        }
                    }

                    // Botón de Carrito
                    IconButton(onClick = onCarritoClick) {
                        Icon(Icons.Default.ShoppingCart, "Carrito")
                    }
                }
            )
        },
        modifier = modifier
    ) { paddingValues ->

        if (productos.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                contentAlignment = Alignment.Center
            ) {
                Text("No hay productos disponibles")
            }
        } else {
            // Grilla de productos
            LazyVerticalGrid(
                columns = GridCells.Fixed(2), // 2 productos por fila
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                contentPadding = PaddingValues(16.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp), // 🟢 Arreglado
                verticalArrangement = Arrangement.spacedBy(16.dp) // 🟢 Arreglado
            ) {
                items(productos) { producto ->
                    ProductoCard(
                        producto = producto,
                        onProductoClick = { onProductoClick(producto.id) }
                    )
                }
            }
        }
    }
}

/**
 * Tarjeta individual para cada producto en la grilla
 */
@Composable
fun ProductoCard(
    producto: Producto,
    onProductoClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onProductoClick() },
        elevation = CardDefaults.cardElevation(4.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface // Fondo blanco sólido para la tarjeta
        )
    ) {
        Column {
            // Imagen del producto (usando el nombre de drawable)
            val context = LocalContext.current
            val imageResId = remember(producto.imagenUrl) {
                context.resources.getIdentifier(
                    producto.imagenUrl,
                    "drawable",
                    context.packageName
                ).let { if (it == 0) R.drawable.frutas_y_verduras else it } // Fallback
            }

            Image(
                painter = painterResource(id = imageResId),
                contentDescription = producto.nombre,
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(1f), // Hacemos la imagen cuadrada 1x1
                contentScale = ContentScale.Crop
            )

            // Nombre y precio
            Column(
                modifier = Modifier.padding(12.dp)
            ) {
                Text(
                    text = producto.nombre,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "$ ${producto.precio.toInt()}",
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }
    }
}
package com.example.labx.ui.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color // <--- IMPORTANTE: Añadir esta línea
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.labx.R

/**
 * PortadaScreen: Pantalla de bienvenida de la tienda
 * * * Funcionalidades:
 * - Muestra nombre y descripción de la tienda
 * - Botón para entrar a productos
 * - Botón para acceder al panel de administración
 * - Información de contacto
 * * * Autor: Prof. Sting Adams Parra Silva
 */
@Composable
fun PortadaScreen(
    onEntrarClick: () -> Unit,
    onAdminClick: () -> Unit
) {
    Surface(
        modifier = Modifier.fillMaxSize(),
        // 🟢 ¡AQUÍ ESTÁ LA SOLUCIÓN! 🟢
        // Hacemos el fondo transparente para que se vea
        // el "velo blanco" y la imagen del MainActivity.
        color = Color.Transparent
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // Icono grande de tienda
            Image(
                painter = painterResource(id = R.drawable.logo),
                contentDescription = "Logo",
                modifier = Modifier.size(240.dp)

            )

            Spacer(modifier = Modifier.height(24.dp))

            // Nombre de la tienda
            Text(
                text = "Corazón de Palta",
                fontSize = 36.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Slogan
            Text(
                text = "Mas fresco imposible",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(40.dp))

            // Descripción
            Card(
                modifier = Modifier.fillMaxWidth(),
                // 🟢 1. FONDO: Blanco Sólido (100% opaco)
                colors = CardDefaults.cardColors(
                    containerColor = Color.White
                ),
                // (Opcional) Sombra para que "flote"
                elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
            ) {
                Column(
                    modifier = Modifier
                        .padding(20.dp)
                        .fillMaxWidth(), // 🟢 2. OCUPAR ANCHO: Para poder centrar

                    // 🟢 3. CENTRADO: Alinea horizontalmente el contenido
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "¡Bienvenido a Corazón de Palta!",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        // Color oscuro para leerse sobre blanco
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Lleva lo mejor del campo a tu mesa \n¿Que vamos a querer hoy?",
                        fontSize = 14.sp,
                        textAlign = TextAlign.Center, // Centra las líneas de este texto
                        // Color oscuro para leerse sobre blanco
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.8f)
                    )
                }
            }

            Spacer(modifier = Modifier.height(48.dp))

            // Botón principal
            Button(
                onClick = onEntrarClick,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary
                )
            ) {
                Text(
                    text = "ENTRAR A LA TIENDA",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Botón Admin
            Button(
                onClick = onAdminClick,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Settings,
                    contentDescription = null,
                    modifier = Modifier.size(24.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Panel Administrador",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Info adicional
            Text(
                text = "Proyecto Educativo MVVM • 2025",
                fontSize = 12.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f)
            )
        }
    }
}

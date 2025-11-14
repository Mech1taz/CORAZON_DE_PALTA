package com.example.labx.domain

import com.example.labx.data.local.entity.CarritoItemEntity
import com.example.labx.data.local.entity.ProductoEntity
import com.example.labx.domain.model.Producto

/**
 * Archivo central para "traducir" (mapear) objetos.
 */

/**
 * Convierte un [ProductoEntity] (Base de Datos) a un [Producto] (UI).
 */
fun ProductoEntity.toDomainModel(): Producto {
    return Producto(
        id = id,
        nombre = nombre,
        descripcion = descripcion,
        precio = precio,
        imagenUrl = imagenUrl,
        categoria = categoria,
        stock = stock
    )
}

/**
 * Convierte un [Producto] (UI) a un [CarritoItemEntity] (Base de Datos).
 * 🟢 MODIFICADO: Incluye la URL de la imagen.
 */
fun Producto.toCartItemEntity(cantidad: Int): CarritoItemEntity {
    return CarritoItemEntity(
        productoId = id,
        nombreProducto = nombre,
        imagenUrl = imagenUrl, // 🟢 La clase CarritoItemEntity ya tiene este campo
        cantidad = cantidad,
        precioTotal = precio * cantidad
    )
}
package com.example.labx.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

/**
 * Entidad que representa un item en el carrito de compras.
 *
 * 🟢 MODIFICADO: Se añadió 'imagenUrl'.
 */
@Entity(
    tableName = "carrito",
    foreignKeys = [
        ForeignKey(
            entity = ProductoEntity::class,
            parentColumns = ["id"],
            childColumns = ["productoId"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class CarritoItemEntity(
    @PrimaryKey
    val productoId: Int,
    val nombreProducto: String,
    val imagenUrl: String, // 🟢 ¡NUEVO CAMPO!
    val cantidad: Int,
    val precioTotal: Double
)
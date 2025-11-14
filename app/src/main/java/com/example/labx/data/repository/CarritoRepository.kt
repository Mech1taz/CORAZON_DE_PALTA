package com.example.labx.data.repository

import com.example.labx.data.local.dao.CarritoDao
import com.example.labx.data.local.entity.CarritoItemEntity
import kotlinx.coroutines.flow.Flow

/**
 * Repositorio para gestionar el Carrito de Compras.
 * Es la "única fuente de verdad" para los datos del carrito.
 * Habla directamente con el CarritoDao.
 */
class CarritoRepository(
    private val carritoDao: CarritoDao
) {

    /**
     * Obtiene todos los items del carrito como un Flow.
     */
    fun obtenerItemsCarrito(): Flow<List<CarritoItemEntity>> {
        return carritoDao.obtenerItemsCarrito()
    }

    /**
     * Obtiene el total del carrito como un Flow.
     */
    fun obtenerTotalCarrito(): Flow<Double?> {
        return carritoDao.obtenerTotalCarrito()
    }

    /**
     * Obtiene un item específico por el ID del producto.
     * (Usado para ver si un producto ya está en el carrito)
     */
    suspend fun obtenerItemPorProductoId(productoId: Int): CarritoItemEntity? {
        return carritoDao.obtenerItemPorProductoId(productoId)
    }

    /**
     * Inserta o actualiza un item en el carrito.
     */
    suspend fun insertarItem(item: CarritoItemEntity) {
        carritoDao.insertarItem(item)
    }

    /**
     * Elimina todos los items del carrito.
     * (Usado por el ViewModel después de pagar)
     */
    suspend fun vaciarCarrito() {
        carritoDao.vaciarCarrito()
    }

    // (Opcional: Aquí podrías añadir más funciones, como)
    // suspend fun eliminarProductoDelCarrito(item: CarritoItemEntity) { ... }
}
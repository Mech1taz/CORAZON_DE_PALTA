package com.example.labx.data.repository

import com.example.labx.data.local.dao.ProductoDao
import com.example.labx.data.local.entity.ProductoEntity
import kotlinx.coroutines.flow.Flow

/**
 * Repositorio para gestionar los Productos.
 */
class ProductoRepositoryImpl(
    private val productoDao: ProductoDao
) {

    /**
     * Obtiene todos los productos (usado por HomeScreen).
     */
    fun obtenerProductos(): Flow<List<ProductoEntity>> {
        return productoDao.obtenerTodosLosProductos()
    }

    /**
     * Inserta un nuevo producto (usado por Admin).
     */
    suspend fun insertarProducto(producto: ProductoEntity) {
        productoDao.insertarProducto(producto)
    }

    /**
     * Actualiza un producto existente (usado por Admin).
     */
    suspend fun actualizarProducto(producto: ProductoEntity) {
        productoDao.actualizarProducto(producto)
    }

    /**
     * Elimina un producto (usado por Admin).
     */
    suspend fun eliminarProducto(producto: ProductoEntity) {
        productoDao.eliminarProducto(producto)
    }

    // --- 🟢 FUNCIONES AÑADIDAS (NECESARIAS PARA EL CARRITO) 🟢 ---

    /**
     * Obtiene un producto por su ID.
     * Usado por CarritoViewModel para verificar stock.
     */
    suspend fun obtenerProductoPorId(id: Int): ProductoEntity? {
        return productoDao.obtenerProductoPorId(id)
    }

    /**
     * Actualiza solo el stock de un producto.
     * Usado por CarritoViewModel después de un pago.
     */
    suspend fun actualizarStock(id: Int, nuevoStock: Int) {
        productoDao.actualizarStock(id, nuevoStock)
    }
}
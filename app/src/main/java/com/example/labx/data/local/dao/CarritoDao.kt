package com.example.labx.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.labx.data.local.entity.CarritoItemEntity
import kotlinx.coroutines.flow.Flow

/**
 * DAO para la tabla 'carrito'
 */
@Dao
interface CarritoDao {

    /**
     * Obtiene todos los items del carrito.
     * Devuelve un Flow para que la UI se actualice automáticamente.
     */
    @Query("SELECT * FROM carrito")
    fun obtenerItemsCarrito(): Flow<List<CarritoItemEntity>>

    /**
     * Calcula el total de la compra sumando todos los 'precioTotal'
     */
    @Query("SELECT SUM(precioTotal) FROM carrito")
    fun obtenerTotalCarrito(): Flow<Double?>

    /**
     * Obtiene un item específico del carrito por el ID del producto.
     */
    @Query("SELECT * FROM carrito WHERE productoId = :productoId")
    suspend fun obtenerItemPorProductoId(productoId: Int): CarritoItemEntity?

    /**
     * Inserta o actualiza un item en el carrito.
     * Si el producto ya está, reemplaza la entrada.
     */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertarItem(item: CarritoItemEntity)

    /**
     * Elimina todos los items del carrito (usado después de pagar).
     */
    @Query("DELETE FROM carrito")
    suspend fun vaciarCarrito()

    // (Opcional: Faltaría un @Delete para eliminar un solo item del carrito)
}
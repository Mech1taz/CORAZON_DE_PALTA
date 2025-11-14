package com.example.labx.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.labx.data.local.dao.CarritoDao
import com.example.labx.data.local.dao.ProductoDao
import com.example.labx.data.local.entity.CarritoItemEntity
import com.example.labx.data.local.entity.ProductoEntity

/**
 * Base de datos principal de la aplicación.
 *
 * 🟢 ACTUALIZADO:
 * - Se añadió 'CarritoItemEntity' a la lista de 'entities'.
 * - Se incrementó la 'version' a 2 (¡importante!).
 * - Se añadió la función 'carritoDao()'.
 */
@Database(
    entities = [
        ProductoEntity::class,
        CarritoItemEntity::class
    ],
    version = 2,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun productoDao(): ProductoDao
    abstract fun carritoDao(): CarritoDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "labx_database"
                )
                    .fallbackToDestructiveMigration()
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
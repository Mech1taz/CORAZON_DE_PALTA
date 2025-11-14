package com.example.labx.ui.viewmodel

import androidx.compose.runtime.Immutable
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.labx.data.local.entity.ProductoEntity
import com.example.labx.data.repository.ProductoRepositoryImpl
import com.example.labx.domain.model.Producto
// 🟢 1. IMPORTAMOS EL MAPPER 🟢
import com.example.labx.domain.toDomainModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@Immutable
data class ProductoUiState(
    val productos: List<Producto> = emptyList(),
    val isLoading: Boolean = true
)

class ProductoViewModel(
    private val repository: ProductoRepositoryImpl
) : ViewModel() {

    private val _uiState = MutableStateFlow(ProductoUiState())
    val uiState: StateFlow<ProductoUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            repository.obtenerProductos()
                // 🟢 2. USAMOS EL MAPPER PARA "TRADUCIR" 🟢
                .map { entities ->
                    entities.map { it.toDomainModel() }
                }
                .collect { productos ->
                    _uiState.update {
                        it.copy(
                            productos = productos,
                            isLoading = false
                        )
                    }
                }
        }
    }

    fun agregarProducto(producto: Producto) {
        viewModelScope.launch {
            // 🟢 3. TRADUCIMOS DE VUELTA A ENTITY PARA GUARDAR 🟢
            repository.insertarProducto(producto.toEntity())
        }
    }

    fun actualizarProducto(producto: Producto) {
        viewModelScope.launch {
            repository.actualizarProducto(producto.toEntity())
        }
    }

    fun eliminarProducto(producto: Producto) {
        viewModelScope.launch {
            repository.eliminarProducto(producto.toEntity())
        }
    }
}

private fun Producto.toEntity(): ProductoEntity {
    return ProductoEntity(
        id = id,
        nombre = nombre,
        descripcion = descripcion,
        precio = precio,
        imagenUrl = imagenUrl,
        categoria = categoria,
        stock = stock
    )
}


class ProductoViewModelFactory(
    private val repository: ProductoRepositoryImpl
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ProductoViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return ProductoViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
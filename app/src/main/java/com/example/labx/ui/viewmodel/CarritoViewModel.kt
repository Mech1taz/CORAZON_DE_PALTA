package com.example.labx.ui.viewmodel

import androidx.compose.runtime.Immutable
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.labx.data.local.entity.CarritoItemEntity
import com.example.labx.data.repository.CarritoRepository
import com.example.labx.data.repository.ProductoRepositoryImpl
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/**
 * Estado de la UI para la pantalla del Carrito.
 */
@Immutable
data class CarritoUiState(
    val items: List<CarritoItemEntity> = emptyList(),
    val total: Double = 0.0,
    val mensajeError: String? = null,
    val pagoExitoso: Boolean = false
)

/**
 * ViewModel para la pantalla CarritoScreen.
 * Maneja toda la lógica de negocio.
 */
class CarritoViewModel(
    private val carritoRepository: CarritoRepository,
    private val productoRepository: ProductoRepositoryImpl
) : ViewModel() {

    private val _uiState = MutableStateFlow(CarritoUiState())
    val uiState: StateFlow<CarritoUiState> = _uiState.asStateFlow()

    init {
        // Combina los items y el total del DAO en un solo State.
        viewModelScope.launch {
            combine(
                carritoRepository.obtenerItemsCarrito(),
                carritoRepository.obtenerTotalCarrito()
            ) { items, total ->
                CarritoUiState(items = items, total = total ?: 0.0)
            }.collect { state ->
                _uiState.value = state
            }
        }
    }

    /**
     * Procesa el pago (simulado).
     */
    fun procesarPago() {
        viewModelScope.launch {
            try {
                // 1. Verificar stock
                for (item in _uiState.value.items) {
                    val productoEnStock = productoRepository.obtenerProductoPorId(item.productoId)

                    if (productoEnStock == null || productoEnStock.stock < item.cantidad) {
                        _uiState.update {
                            it.copy(mensajeError = "¡Stock insuficiente para ${item.nombreProducto}!")
                        }
                        return@launch // Detiene el pago
                    }
                }

                // 2. Si hay stock, descontar
                for (item in _uiState.value.items) {
                    val productoEnStock = productoRepository.obtenerProductoPorId(item.productoId)!!
                    val nuevoStock = productoEnStock.stock - item.cantidad
                    productoRepository.actualizarStock(item.productoId, nuevoStock)
                }

                // 3. Vaciar el carrito
                carritoRepository.vaciarCarrito()

                // 4. Notificar a la UI
                _uiState.update { it.copy(pagoExitoso = true) }

            } catch (e: Exception) {
                _uiState.update { it.copy(mensajeError = "Error al procesar el pago: ${e.message}") }
            }
        }
    }

    /**
     * Resetea el estado de 'pagoExitoso' para permitir al usuario
     * volver a la tienda desde la pantalla de éxito.
     */
    fun resetearEstadoPago() {
        _uiState.update { it.copy(pagoExitoso = false) }
    }

    /**
     * Limpia el mensaje de error una vez mostrado.
     */
    fun limpiarMensajeError() {
        _uiState.update { it.copy(mensajeError = null) }
    }
}

/**
 * Factory (Fábrica) para crear el CarritoViewModel.
 * Esto es necesario porque el ViewModel tiene un constructor
 * que recibe los repositorios.
 */
class CarritoViewModelFactory(
    private val carritoRepository: CarritoRepository,
    private val productoRepository: ProductoRepositoryImpl
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(CarritoViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return CarritoViewModel(carritoRepository, productoRepository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
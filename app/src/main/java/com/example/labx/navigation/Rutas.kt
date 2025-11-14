package com.example.labx.ui.navigation

/**
 * Rutas: Nombres de las pantallas para navegación
 *
 * ¿Por qué usar constantes?
 * - Evita errores de tipeo ("home" vs "Home" vs "HOME")
 * - Fácil de cambiar en un solo lugar
 * - Autocompletado del IDE
 *
 * Autor: Prof. Sting Adams Parra Silva
 * (Modificado para incluir flujo de sesión de cliente)
 */
object Rutas {
    // --- Rutas Principales ---
    const val PORTADA = "portada"
    const val HOME = "home"
    const val DETALLE = "detalle" // Se usa como "detalle/{productoId}"
    const val CARRITO = "carrito"

    // --- Rutas de Sesión de Cliente ---
    const val REGISTRO = "registro"
    const val LOGIN_USUARIO = "login_usuario" // Se usa como "login_usuario?redirect={redirect}"
    const val PERFIL_USUARIO = "perfil_usuario"

    // --- Ruta de Pago ---
    const val PAGO_EXITOSO = "pago_exitoso"

    // --- Rutas de Administración ---
    const val LOGIN_ADMIN = "login_admin"
    const val PANEL_ADMIN = "panel_admin"
    const val FORMULARIO_PRODUCTO = "formulario_producto?productoId={productoId}"

    // --- Funciones helper (ayudantes) ---

    /**
     * Crea la ruta para navegar al detalle de un producto específico.
     * Ej: "detalle/5"
     */
    fun detalleConId(id: Int) = "detalle/$id"

    /**
     * Crea la ruta para navegar al formulario para editar un producto.
     * Ej: "formulario_producto?productoId=5"
     */
    fun formularioEditar(id: Int) = "formulario_producto?productoId=$id"
}
package com.example.labx.data.local

import android.content.Context
import androidx.core.content.edit

/**
 * Gestiona las SharedPreferences para la sesión de Admin y Usuario.
 *
 * Autor: Prof. Sting Adams Parra Silva
 * (Modificado para incluir sesión de Cliente)
 */
class PreferenciasManager(context: Context) {

    private val sharedPreferences =
        context.getSharedPreferences("LabXPrefs", Context.MODE_PRIVATE)

    // --- Claves para ADMIN ---
    private val KEY_IS_ADMIN_LOGUEADO = "is_admin_logueado"
    private val KEY_ADMIN_USERNAME = "admin_username"

    // --- Claves para USUARIO (CLIENTE) ---
    private val KEY_IS_USUARIO_LOGUEADO = "is_usuario_logueado"
    private val KEY_USUARIO_EMAIL = "usuario_email"

    // --- Funciones de ADMIN ---

    fun guardarSesionAdmin(username: String) {
        sharedPreferences.edit {
            putBoolean(KEY_IS_ADMIN_LOGUEADO, true)
            putString(KEY_ADMIN_USERNAME, username)
        }
    }

    fun cerrarSesionAdmin() {
        sharedPreferences.edit {
            remove(KEY_IS_ADMIN_LOGUEADO)
            remove(KEY_ADMIN_USERNAME)
        }
    }

    fun estaAdminLogueado(): Boolean {
        return sharedPreferences.getBoolean(KEY_IS_ADMIN_LOGUEADO, false)
    }

    fun obtenerUsernameAdmin(): String? {
        return sharedPreferences.getString(KEY_ADMIN_USERNAME, null)
    }

    fun validarCredencialesAdmin(user: String, pass: String): Boolean {
        // En una app real, esto no estaría hardcodeado.
        return user == "admin" && pass == "admin123"
    }


    /**
     * Guarda la sesión del cliente al iniciar sesión.
     */
    fun guardarSesionUsuario(email: String) {
        sharedPreferences.edit {
            putBoolean(KEY_IS_USUARIO_LOGUEADO, true)
            putString(KEY_USUARIO_EMAIL, email)
        }
    }

    /**
     * Cierra la sesión del cliente (llamado desde PerfilScreen).
     */
    fun cerrarSesionUsuario() {
        sharedPreferences.edit {
            remove(KEY_IS_USUARIO_LOGUEADO)
            remove(KEY_USUARIO_EMAIL)
        }
    }

    /**
     * Verifica si hay un cliente logueado (usado por NavGraph y HomeScreen).
     */
    fun estaUsuarioLogueado(): Boolean {
        return sharedPreferences.getBoolean(KEY_IS_USUARIO_LOGUEADO, false)
    }

    /**
     * Obtiene el email del cliente para mostrar en PerfilScreen.
     */
    fun obtenerEmailUsuario(): String? {
        return sharedPreferences.getString(KEY_USUARIO_EMAIL, null)
    }

    /**
     * Valida las credenciales del cliente (usado por LoginUsuarioScreen).
     * TODO: Deberías reemplazar esto con una búsqueda en Room (UsuarioDao).
     */
    fun validarCredencialesUsuario(email: String, pass: String): Boolean {
        // Simulación: En la app real, buscarías en la BD de Room.
        // val usuario = usuarioDao.findByEmail(email)
        // return usuario != null && usuario.password == pass
        return true // Simulación para que siempre funcione el login
    }
}
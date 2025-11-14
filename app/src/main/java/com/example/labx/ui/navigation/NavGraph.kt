package com.example.labx.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.labx.data.local.PreferenciasManager
// 🟢 1. CORRECCIÓN DEL ERROR DE TIPEO AQUÍ 🟢
import com.example.labx.data.repository.CarritoRepository
import com.example.labx.data.repository.ProductoRepositoryImpl
import com.example.labx.ui.screen.AdminPanelScreen
import com.example.labx.ui.screen.CarritoScreen
import com.example.labx.ui.screen.DetalleProductoScreen
import com.example.labx.ui.screen.FormularioProductoScreen
import com.example.labx.ui.screen.HomeScreen
import com.example.labx.ui.screen.LoginAdminScreen
import com.example.labx.ui.screen.LoginUsuarioScreen
import com.example.labx.ui.screen.PagoExitosoScreen
import com.example.labx.ui.screen.PerfilScreen
import com.example.labx.ui.screen.PortadaScreen
import com.example.labx.ui.screen.RegistroScreen
import com.example.labx.ui.viewmodel.CarritoViewModel
import com.example.labx.ui.viewmodel.CarritoViewModelFactory
import com.example.labx.ui.viewmodel.ProductoViewModel

/**
 * NavGraph: Define todas las rutas de navegación de la app
 * (Modificado para incluir el flujo de sesión de cliente)
 */
@Composable
fun NavGraph(
    navController: NavHostController,
    productoRepository: ProductoRepositoryImpl,
    // 🟢 2. NOMBRE CORREGIDO 🟢
    carritoRepository: CarritoRepository,
    preferenciasManager: PreferenciasManager,
    productoViewModel: ProductoViewModel,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = Rutas.PORTADA,
        modifier = modifier
    ) {

        // Ruta 0: Portada
        composable(route = Rutas.PORTADA) {
            PortadaScreen(
                onEntrarClick = {
                    navController.navigate(Rutas.HOME) {
                        popUpTo(Rutas.PORTADA) { inclusive = true }
                    }
                },
                onAdminClick = {
                    navController.navigate(Rutas.LOGIN_ADMIN)
                }
            )
        }

        // Ruta 1: Home
        composable(route = Rutas.HOME) {
            HomeScreen(
                productoRepository = productoRepository,
                carritoRepository = carritoRepository,
                estaLogueado = preferenciasManager.estaUsuarioLogueado(),
                onProductoClick = { productoId ->
                    navController.navigate(Rutas.detalleConId(productoId))
                },
                onCarritoClick = {
                    if (preferenciasManager.estaUsuarioLogueado()) {
                        navController.navigate(Rutas.CARRITO)
                    } else {
                        navController.navigate("${Rutas.LOGIN_USUARIO}?redirect=${Rutas.CARRITO}")
                    }
                },
                onLoginClick = {
                    navController.navigate("${Rutas.LOGIN_USUARIO}?redirect=${Rutas.PERFIL_USUARIO}")
                },
                onPerfilClick = {
                    navController.navigate(Rutas.PERFIL_USUARIO)
                },
                onVolverPortada = {
                    navController.navigate(Rutas.PORTADA) {
                        popUpTo(Rutas.HOME) { inclusive = true }
                    }
                }
            )
        }

        // Ruta 2: Detalle de producto
        composable(
            route = "${Rutas.DETALLE}/{productoId}",
            arguments = listOf(navArgument("productoId") { type = NavType.IntType })
        ) { backStackEntry ->
            val productoId = backStackEntry.arguments?.getInt("productoId") ?: 0
            DetalleProductoScreen(
                productoId = productoId,
                productoRepository = productoRepository,
                carritoRepository = carritoRepository,
                onVolverClick = {
                    navController.popBackStack()
                }
            )
        }

        // Ruta 3: Carrito
        composable(route = Rutas.CARRITO) {
            if (!preferenciasManager.estaUsuarioLogueado()) {
                LaunchedEffect(Unit) {
                    navController.navigate(Rutas.PAGO_EXITOSO) { popUpTo(0) }
                }
                return@composable
            }

            // Creamos el ViewModel
            val carritoViewModel: CarritoViewModel = viewModel(
                factory = CarritoViewModelFactory(carritoRepository, productoRepository)
            )

            // 🟢 3. AHORA 'CarritoScreen' RECIBE EL VIEWMODEL 🟢
            CarritoScreen(
                viewModel = carritoViewModel,
                onVolverClick = {
                    navController.popBackStack()
                },
                onPagoExitoso = {
                    navController.navigate(Rutas.PAGO_EXITOSO) {
                        popUpTo(Rutas.HOME)
                    }
                },
                onProductoClick = { productoId ->
                    navController.navigate(Rutas.detalleConId(productoId))
                }
            )
        }

        // Ruta 4: Registro de cliente
        composable(route = Rutas.REGISTRO) {
            RegistroScreen(
                onVolverClick = {
                    navController.popBackStack()
                },
                onRegistroExitoso = {
                    navController.navigate("${Rutas.LOGIN_USUARIO}?redirect=${Rutas.PERFIL_USUARIO}") {
                        popUpTo(Rutas.PORTADA)
                    }
                }
            )
        }

        // Ruta 5: Login Admin
        composable(route = Rutas.LOGIN_ADMIN) {
            LoginAdminScreen(
                onLoginExitoso = {
                    navController.navigate(Rutas.PANEL_ADMIN) {
                        popUpTo(Rutas.LOGIN_ADMIN) { inclusive = true }
                    }
                },
                onVolverClick = {
                    navController.navigate(Rutas.PORTADA) {
                        popUpTo(Rutas.PORTADA) { inclusive = true }
                    }
                },
                onValidarCredenciales = preferenciasManager::validarCredencialesAdmin,
                onGuardarSesion = preferenciasManager::guardarSesionAdmin
            )
        }

        // Ruta 6: Panel Admin
        composable(route = Rutas.PANEL_ADMIN) {
            if (!preferenciasManager.estaAdminLogueado()) {
                LaunchedEffect(Unit) {
                    navController.navigate(Rutas.LOGIN_ADMIN) { popUpTo(0) }
                }
                return@composable
            }
            val productos by productoViewModel.uiState.collectAsState()
            AdminPanelScreen(
                productos = productos.productos,
                usernameAdmin = preferenciasManager.obtenerUsernameAdmin() ?: "Admin",
                onAgregarProducto = {
                    navController.navigate("formulario_producto?productoId=-1")
                },
                onEditarProducto = { producto ->
                    navController.navigate(Rutas.formularioEditar(producto.id))
                },
                onEliminarProducto = { producto ->
                    productoViewModel.eliminarProducto(producto)
                },
                onCerrarSesion = {
                    preferenciasManager.cerrarSesionAdmin()
                    navController.navigate(Rutas.PORTADA) {
                        popUpTo(0)
                    }
                }
            )
        }

        // Ruta 7: Formulario Producto (Admin)
        composable(
            route = Rutas.FORMULARIO_PRODUCTO,
            arguments = listOf(navArgument("productoId") { type = NavType.IntType; defaultValue = -1 })
        ) { backStackEntry ->
            val productoId = backStackEntry.arguments?.getInt("productoId") ?: -1
            val productos by productoViewModel.uiState.collectAsState()
            val productoEditar = if (productoId != -1) productos.productos.find { it.id == productoId } else null

            FormularioProductoScreen(
                productoExistente = productoEditar,
                onGuardar = { producto ->
                    if (producto.id == 0) productoViewModel.agregarProducto(producto)
                    else productoViewModel.actualizarProducto(producto)
                    navController.popBackStack()
                },
                onCancelar = { navController.popBackStack() }
            )
        }

        // Ruta 8: Login Usuario (Cliente)
        composable(
            route = "${Rutas.LOGIN_USUARIO}?redirect={redirect}",
            arguments = listOf(navArgument("redirect") { defaultValue = Rutas.PERFIL_USUARIO })
        ) { backStackEntry ->
            val rutaRedireccion = backStackEntry.arguments?.getString("redirect") ?: Rutas.PERFIL_USUARIO

            LoginUsuarioScreen(
                onLoginExitoso = {
                    navController.navigate(rutaRedireccion) {
                        popUpTo(Rutas.HOME)
                    }
                },
                onVolverClick = {
                    navController.popBackStack()
                },
                onIrARegistro = {
                    navController.navigate(Rutas.REGISTRO)
                },
                onValidarCredenciales = preferenciasManager::validarCredencialesUsuario,
                onGuardarSesion = preferenciasManager::guardarSesionUsuario
            )
        }

        // Ruta 9: Perfil de Usuario (Cliente)
        composable(route = Rutas.PERFIL_USUARIO) {
            if (!preferenciasManager.estaUsuarioLogueado()) {
                LaunchedEffect(Unit) {
                    navController.navigate(Rutas.PORTADA) { popUpTo(0) }
                }
                return@composable
            }

            PerfilScreen(
                emailUsuario = preferenciasManager.obtenerEmailUsuario() ?: "Usuario",
                onVolverClick = {
                    navController.popBackStack()
                },
                onCerrarSesionClick = {
                    preferenciasManager.cerrarSesionUsuario()
                    navController.navigate(Rutas.PORTADA) {
                        popUpTo(0)
                    }
                }
            )
        }

        // Ruta 10: Pago Exitoso
        composable(route = Rutas.PAGO_EXITOSO) {
            PagoExitosoScreen(
                onVolverAlInicioClick = {
                    navController.navigate(Rutas.HOME) {
                        popUpTo(Rutas.PORTADA) { inclusive = true } // Limpia hasta la portada
                    }
                }
            )
        }
    }
}
package com.example.labx.data.local

import android.content.Context
import com.example.labx.domain.model.Producto
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

/**
 * ProductoInicializador: Carga productos de ejemplo en la BD
 * 
 * Se ejecuta la primera vez que se abre la app
 * Permite tener datos de prueba sin conectarse a una API
 * 
 * Autor: Prof. Sting Adams Parra Silva
 */
object ProductoInicializador {
    
    /**
     * Inserta productos de ejemplo si la base de datos está vacía
     */
    fun inicializarProductos(context: Context) {
        val database = AppDatabase.getDatabase(context)
        val productoDao = database.productoDao()
        
        // Ejecutar en background (no bloquear la UI)
        CoroutineScope(Dispatchers.IO).launch {
            // Solo insertar si no hay productos
            val productosExistentes = productoDao.obtenerProductoPorId(1)
            if (productosExistentes == null) {
                val productosDeEjemplo = listOf(
                    Producto(
                        id = 1,
                        nombre = "Ajo",
                        descripcion = "Ajos frescos y aromáticos, perfectos para realzar el sabor de tus comidas favoritas.",
                        precio = 800.0,
                        imagenUrl = "ajo",
                        categoria = "Hortaliza",
                        stock = 50
                    ),
                    Producto(
                        id = 2,
                        nombre = "Alcachofa",
                        descripcion = "Deliciosas alcachofas tiernas, ideales para acompañar tus platos más saludables.",
                        precio = 1200.0,
                        imagenUrl = "alcachofa",
                        categoria = "Hortaliza",
                        stock = 30
                    ),
                    Producto(
                        id = 3,
                        nombre = "Alcayota",
                        descripcion = "Dulce y suave alcayota, perfecta para preparar mermeladas caseras irresistibles.",
                        precio = 1500.0,
                        imagenUrl = "alcayota",
                        categoria = "Fruta",
                        stock = 20
                    ),
                    Producto(
                        id = 4,
                        nombre = "Almendra",
                        descripcion = "Crujientes y deliciosas almendras, una opción saludable para tus snacks o postres.",
                        precio = 3500.0,
                        imagenUrl = "almendra",
                        categoria = "Fruto seco",
                        stock = 40
                    ),
                    Producto(
                        id = 5,
                        nombre = "Arándano",
                        descripcion = "Frescos arándanos llenos de sabor y antioxidantes, ideales para jugos o repostería.",
                        precio = 2500.0,
                        imagenUrl = "arandano",
                        categoria = "Fruta",
                        stock = 35
                    ),
                    Producto(
                        id = 6,
                        nombre = "Arveja",
                        descripcion = "Tiernas arvejas verdes, perfectas para sopas, guisos y ensaladas llenas de color.",
                        precio = 1000.0,
                        imagenUrl = "arveja",
                        categoria = "Legumbre",
                        stock = 45
                    ),
                    Producto(
                        id = 7,
                        nombre = "Avena",
                        descripcion = "Natural y nutritiva avena, ideal para desayunos energéticos o deliciosos batidos.",
                        precio = 1800.0,
                        imagenUrl = "avena",
                        categoria = "Cereal",
                        stock = 25
                    ),
                    Producto(
                        id = 8,
                        nombre = "Berenjena",
                        descripcion = "Berenjenas frescas y brillantes, perfectas para asar, rellenar o preparar al horno.",
                        precio = 1200.0,
                        imagenUrl = "berenjena",
                        categoria = "Hortaliza",
                        stock = 30
                    ),
                    Producto(
                        id = 9,
                        nombre = "Betarraga",
                        descripcion = "Betarragas dulces y jugosas, ideales para ensaladas o jugos llenos de energía.",
                        precio = 900.0,
                        imagenUrl = "beterraga",
                        categoria = "Hortaliza",
                        stock = 40
                    ),
                    Producto(
                        id = 10,
                        nombre = "Brócoli",
                        descripcion = "Brócoli fresco y tierno, excelente para preparar comidas saludables y llenas de sabor.",
                        precio = 1300.0,
                        imagenUrl = "brocoli",
                        categoria = "Hortaliza",
                        stock = 35
                    ),
                    Producto(
                        id = 11,
                        nombre = "Calabaza",
                        descripcion = "Dulce calabaza de textura suave, ideal para sopas cremosas o ricos postres.",
                        precio = 1500.0,
                        imagenUrl = "calabaza",
                        categoria = "Hortaliza",
                        stock = 25
                    ),
                    Producto(
                        id = 12,
                        nombre = "Caqui",
                        descripcion = "Caquis maduros y jugosos, con un sabor dulce irresistible para disfrutar frescos.",
                        precio = 1600.0,
                        imagenUrl = "caqui",
                        categoria = "Fruta",
                        stock = 20
                    ),
                    Producto(
                        id = 13,
                        nombre = "Castaña",
                        descripcion = "Castañas frescas y sabrosas, perfectas para asar o usar en recetas otoñales.",
                        precio = 4000.0,
                        imagenUrl = "castana",
                        categoria = "Fruto seco",
                        stock = 30
                    ),
                    Producto(
                        id = 14,
                        nombre = "Cebolla",
                        descripcion = "Cebollas frescas y crujientes, indispensables para dar sabor a tus comidas.",
                        precio = 700.0,
                        imagenUrl = "cebolla",
                        categoria = "Hortaliza",
                        stock = 60
                    ),
                    Producto(
                        id = 15,
                        nombre = "Cebolla Morada",
                        descripcion = "Cebollas moradas de sabor suave y color vibrante, perfectas para ensaladas frescas.",
                        precio = 800.0,
                        imagenUrl = "cebolla_morada",
                        categoria = "Hortaliza",
                        stock = 50
                    ),
                    Producto(
                        id = 16,
                        nombre = "Cebollín",
                        descripcion = "Cebollín fresco y aromático, ideal para darle un toque especial a tus comidas.",
                        precio = 500.0,
                        imagenUrl = "cebollin",
                        categoria = "Hortaliza",
                        stock = 40
                    ),
                    Producto(
                        id = 17,
                        nombre = "Cereza",
                        descripcion = "Cerezas dulces y jugosas, una delicia perfecta para postres o disfrutar al natural.",
                        precio = 3000.0,
                        imagenUrl = "cereza",
                        categoria = "Fruta",
                        stock = 25
                    ),
                    Producto(
                        id = 18,
                        nombre = "Chirimoya",
                        descripcion = "Chirimoyas cremosas y fragantes, con un sabor tropical que conquista el paladar.",
                        precio = 2500.0,
                        imagenUrl = "chirimoya",
                        categoria = "Fruta",
                        stock = 20
                    ),
                    Producto(
                        id = 19,
                        nombre = "Choclo",
                        descripcion = "Dulces granos de choclo, perfectos para humitas, pastel de choclo o acompañamientos.",
                        precio = 1000.0,
                        imagenUrl = "choclo",
                        categoria = "Hortaliza",
                        stock = 45
                    ),
                    Producto(
                        id = 20,
                        nombre = "Cilantro",
                        descripcion = "Cilantro fresco y aromático, el toque verde que realza cualquier preparación.",
                        precio = 400.0,
                        imagenUrl = "cilantro",
                        categoria = "Hierba",
                        stock = 60
                    ),
                    Producto(
                        id = 21,
                        nombre = "Coliflor",
                        descripcion = "Coliflores tiernas y blancas, ideales para hornear o preparar al vapor.",
                        precio = 1300.0,
                        imagenUrl = "coliflor",
                        categoria = "Hortaliza",
                        stock = 30
                    ),
                    Producto(
                        id = 22,
                        nombre = "Espárrago",
                        descripcion = "Espárragos verdes frescos, perfectos para acompañar carnes o preparar ensaladas gourmet.",
                        precio = 2000.0,
                        imagenUrl = "esparrago",
                        categoria = "Hortaliza",
                        stock = 25
                    ),
                    Producto(
                        id = 23,
                        nombre = "Espinaca",
                        descripcion = "Hojas de espinaca frescas y tiernas, ideales para ensaladas o jugos naturales.",
                        precio = 900.0,
                        imagenUrl = "espinaca",
                        categoria = "Hortaliza",
                        stock = 40
                    ),
                    Producto(
                        id = 24,
                        nombre = "Frambuesa",
                        descripcion = "Frambuesas dulces y fragantes, perfectas para postres, batidos o comer al natural.",
                        precio = 2800.0,
                        imagenUrl = "frambuesa",
                        categoria = "Fruta",
                        stock = 25
                    ),
                    Producto(
                        id = 25,
                        nombre = "Frutilla",
                        descripcion = "Dulces y jugosas frutillas, irresistibles para postres, jugos o desayunos.",
                        precio = 2200.0,
                        imagenUrl = "frutilla",
                        categoria = "Fruta",
                        stock = 35
                    ),
                    Producto(
                        id = 26,
                        nombre = "Granada",
                        descripcion = "Granadas frescas y llenas de color, ideales para ensaladas o jugos antioxidantes.",
                        precio = 1800.0,
                        imagenUrl = "granada",
                        categoria = "Fruta",
                        stock = 20
                    ),
                    Producto(
                        id = 27,
                        nombre = "Grosella",
                        descripcion = "Pequeñas y vibrantes grosellas, con un sabor único para mermeladas y postres.",
                        precio = 2600.0,
                        imagenUrl = "grosella",
                        categoria = "Fruta",
                        stock = 20
                    ),
                    Producto(
                        id = 28,
                        nombre = "Haba",
                        descripcion = "Habas frescas y suaves, perfectas para preparar guisos o ensaladas tradicionales.",
                        precio = 1200.0,
                        imagenUrl = "haba",
                        categoria = "Legumbre",
                        stock = 40
                    ),
                    Producto(
                        id = 29,
                        nombre = "Kiwi",
                        descripcion = "Kiwis verdes y jugosos, refrescantes y llenos de vitamina C.",
                        precio = 1500.0,
                        imagenUrl = "kiwi",
                        categoria = "Fruta",
                        stock = 30
                    ),
                    Producto(
                        id = 30,
                        nombre = "Lechuga",
                        descripcion = "Lechugas frescas y crujientes, perfectas para ensaladas ligeras y saludables.",
                        precio = 700.0,
                        imagenUrl = "lechuga",
                        categoria = "Hortaliza",
                        stock = 50
                    ),
                    Producto(
                        id = 31,
                        nombre = "Limón",
                        descripcion = "Limones jugosos y aromáticos, ideales para aderezos, bebidas y postres.",
                        precio = 900.0,
                        imagenUrl = "limon",
                        categoria = "Fruta",
                        stock = 45
                    ),
                    Producto(
                        id = 32,
                        nombre = "Mandarina",
                        descripcion = "Mandarinas dulces y fáciles de pelar, el snack perfecto para cualquier momento.",
                        precio = 1000.0,
                        imagenUrl = "mandarina",
                        categoria = "Fruta",
                        stock = 40
                    ),
                    Producto(
                        id = 33,
                        nombre = "Manzana",
                        descripcion = "Dulces y jugosas manzanas, ideales para degustar o preparar deliciosas recetas con ellas.",
                        precio = 1200.0,
                        imagenUrl = "manzana",
                        categoria = "Fruta",
                        stock = 60
                    ),
                    Producto(
                        id = 34,
                        nombre = "Melón Calameño",
                        descripcion = "Melones calameños dulces y aromáticos, perfectos para disfrutar bien fríos.",
                        precio = 1800.0,
                        imagenUrl = "melon_calameno",
                        categoria = "Fruta",
                        stock = 25
                    ),
                    Producto(
                        id = 35,
                        nombre = "Melón Tuna",
                        descripcion = "Melón tuna refrescante y suave, el postre natural perfecto para el verano.",
                        precio = 1600.0,
                        imagenUrl = "melon_tuna",
                        categoria = "Fruta",
                        stock = 25
                    ),
                    Producto(
                        id = 36,
                        nombre = "Membrillo",
                        descripcion = "Membrillos frescos y firmes, perfectos para preparar dulces y mermeladas caseras.",
                        precio = 1400.0,
                        imagenUrl = "membrillo",
                        categoria = "Fruta",
                        stock = 20
                    ),
                    Producto(
                        id = 37,
                        nombre = "Naranja",
                        descripcion = "Naranjas dulces y jugosas, llenas de vitamina C para refrescar tus días.",
                        precio = 1000.0,
                        imagenUrl = "naranja",
                        categoria = "Fruta",
                        stock = 50
                    ),
                    Producto(
                        id = 38,
                        nombre = "Palta Hass",
                        descripcion = "Paltas Hass cremosas y deliciosas, perfectas para tostadas, ensaladas o guacamole.",
                        precio = 2500.0,
                        imagenUrl = "palta_hass",
                        categoria = "Fruta",
                        stock = 35
                    ),
                    Producto(
                        id = 39,
                        nombre = "Pepino",
                        descripcion = "Pepinos frescos y crujientes, ideales para ensaladas o jugos naturales.",
                        precio = 800.0,
                        imagenUrl = "pepino",
                        categoria = "Hortaliza",
                        stock = 45
                    ),
                    Producto(
                        id = 40,
                        nombre = "Pepino Dulce",
                        descripcion = "Pepinos dulces y jugosos, con un sabor suave y refrescante.",
                        precio = 1200.0,
                        imagenUrl = "pepino_dulce",
                        categoria = "Fruta",
                        stock = 30
                    ),
                    Producto(
                        id = 41,
                        nombre = "Pera",
                        descripcion = "Peras dulces y aromáticas, perfectas para postres, ensaladas o disfrutar frescas.",
                        precio = 1200.0,
                        imagenUrl = "pera",
                        categoria = "Fruta",
                        stock = 40
                    ),
                    Producto(
                        id = 42,
                        nombre = "Pimentón",
                        descripcion = "Pimentones coloridos y jugosos, ideales para rellenar, asar o saltear.",
                        precio = 1000.0,
                        imagenUrl = "pimenton",
                        categoria = "Hortaliza",
                        stock = 35
                    ),
                    Producto(
                        id = 43,
                        nombre = "Pomelo",
                        descripcion = "Pomelos frescos y aromáticos, perfectos para jugos refrescantes y llenos de sabor.",
                        precio = 1100.0,
                        imagenUrl = "pomelo",
                        categoria = "Fruta",
                        stock = 30
                    ),
                    Producto(
                        id = 44,
                        nombre = "Poroto Verde",
                        descripcion = "Porotos verdes tiernos y sabrosos, excelentes para ensaladas y guisos caseros.",
                        precio = 1000.0,
                        imagenUrl = "poroto_verde",
                        categoria = "Hortaliza",
                        stock = 40
                    ),
                    Producto(
                        id = 45,
                        nombre = "Rabanito",
                        descripcion = "Rabanitos frescos y crocantes, el toque picante ideal para tus ensaladas.",
                        precio = 700.0,
                        imagenUrl = "rabanito",
                        categoria = "Hortaliza",
                        stock = 35
                    ),
                    Producto(
                        id = 46,
                        nombre = "Repollo Blanco",
                        descripcion = "Repollo blanco fresco y firme, ideal para ensaladas o guisos familiares.",
                        precio = 1000.0,
                        imagenUrl = "repollo_blanco",
                        categoria = "Hortaliza",
                        stock = 30
                    ),
                    Producto(
                        id = 47,
                        nombre = "Repollo Morado",
                        descripcion = "Repollo morado crujiente y colorido, perfecto para ensaladas frescas y saludables.",
                        precio = 1100.0,
                        imagenUrl = "repollo_morado",
                        categoria = "Hortaliza",
                        stock = 30
                    ),
                    Producto(
                        id = 48,
                        nombre = "Sandía",
                        descripcion = "Sandías dulces, jugosas y refrescantes, ideales para los días de calor.",
                        precio = 2500.0,
                        imagenUrl = "sandia",
                        categoria = "Fruta",
                        stock = 20
                    ),
                    Producto(
                        id = 49,
                        nombre = "Uva",
                        descripcion = "Uvas dulces y frescas, una opción deliciosa para picar o preparar jugos naturales.",
                        precio = 1800.0,
                        imagenUrl = "uva",
                        categoria = "Fruta",
                        stock = 40
                    ),
                    Producto(
                        id = 50,
                        nombre = "Zanahoria",
                        descripcion = "Zanahorias frescas y crocantes, perfectas para jugos, ensaladas o snacks saludables.",
                        precio = 800.0,
                        imagenUrl = "zanahoria",
                        categoria = "Hortaliza",
                        stock = 50
                    ),
                    Producto(
                        id = 51,
                        nombre = "Zapallo",
                        descripcion = "Zapallos dulces y suaves, ideales para cremas, guisos o deliciosos postres caseros.",
                        precio = 1300.0,
                        imagenUrl = "zapallo",
                        categoria = "Hortaliza",
                        stock = 25
                    )
                )
                
                // Insertar en la base de datos
                productoDao.insertarProductos(productosDeEjemplo.map { it.toEntity() })
            }
        }
    }
}

// Extension function para convertir Producto a ProductoEntity
private fun Producto.toEntity() = com.example.labx.data.local.entity.ProductoEntity(
    id = id,
    nombre = nombre,
    descripcion = descripcion,
    precio = precio,
    imagenUrl = imagenUrl,
    categoria = categoria,
    stock = stock
)

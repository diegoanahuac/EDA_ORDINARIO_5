# Proyecto Ordinario · Estructuras de Datos y Algoritmos

Universidad Anáhuac Mayab · Estructuras de Datos y Algoritmos (202660_50560) · Lizbeth Hernández Olán

**Equipo ProyectoFinal 5:** Aranza Aguilar Madrigal, Ariana Belén Chinchilla Salazar, Diego Kamil Olea Ruiz, Erwin Deangelo Torres.

Este repositorio junta los seis proyectos del ordinario en un solo programa en Java. Cada proyecto conserva sus clases y su estructura de datos, y además tiene su propia pantalla gráfica e interactiva dentro de un **dashboard hecho con Swing** (solo Java, sin librerías externas).

![Inicio del dashboard](docs/capturas/00_inicio.png)

| # | Proyecto | Estructura | Paquete |
|---|---|---|---|
| 1 | Resistencia eléctrica | Arreglos | `resistencia` |
| 2 | Carrito de compras | Listas enlazadas | `carrito` |
| 3 | Navegador web | Pilas (LIFO) | `navegador` |
| 4 | Cola de impresión | Colas (FIFO) | `cola` |
| 5 | Sistema de archivos | Árbol binario de búsqueda | `archivos` |
| 6 | Ruta mágica (Yucatán) | Grafo ponderado · Dijkstra | `rutamagica` |

## Cómo ejecutarlo

Requisito: JDK 17 o superior.

```bash
./ejecutar.sh
```

En Windows: `ejecutar.bat`. El script compila todo en `out/` y abre el dashboard.

### Desde la terminal de Windows (CMD)

1. Descarga el [ZIP del repositorio](https://github.com/diegoanahuac/EDA_ORDINARIO_5/archive/refs/heads/main.zip) y extráelo con clic derecho › **Extraer todo** (por defecto queda en Descargas).
2. Abre **Símbolo del sistema** (tecla Windows, escribe `cmd` y Enter).
3. Entra a la carpeta del proyecto con `cd` y ejecuta el script:

```bat
cd %USERPROFILE%\Downloads\EDA_ORDINARIO_5-main\EDA_ORDINARIO_5-main
ejecutar.bat
```

"Extraer todo" crea una carpeta con el nombre del ZIP y adentro otra con el mismo nombre; por eso la ruta lo repite. Si la extrajiste en otro lugar, escribe `cd ` y arrastra la carpeta a la ventana de CMD para pegar su ruta. Si está en otra unidad (por ejemplo `D:`), usa `cd /d D:\ruta\de\la\carpeta`.

Para comprobar que estás en la carpeta correcta, `dir` debe mostrar `ejecutar.bat`, `src` y `datos`.

| Comando | Para qué sirve |
|---|---|
| `cd nombre` | Entra a una carpeta |
| `cd ..` | Sube una carpeta (si entraste de más) |
| `dir` | Lista lo que hay en la carpeta actual |
| `javac -version` | Confirma que el JDK está instalado (17 o superior) |
| `ejecutar.bat` | Compila y abre el dashboard |
| `ejecutar.bat carrito` | Abre un proyecto en su versión de consola |

En **PowerShell** el script se ejecuta con `.\ejecutar.bat`.

Cada proyecto también conserva su versión de consola:

```bash
./ejecutar.sh carrito
```

Las opciones son `resistencia`, `carrito`, `navegador`, `cola`, `archivos` y `ruta`.

Sin scripts:

```bash
javac -encoding UTF-8 -d out $(find src -name '*.java')
java -cp out dashboard.Dashboard
```

## El dashboard

La barra lateral lleva a cada proyecto por separado; la pantalla de inicio tiene una tarjeta por proyecto con un dibujo de su estructura. Cada proyecto tiene una barra inferior que explica lo que acaba de pasar (verde = correcto, ámbar = aviso, rojo = error de validación).

### 1. Resistencia eléctrica (arreglos)

- Escribe un valor (10 Ω a 99 000 000 000 Ω) y la resistencia se dibuja con sus tres bandas, el dígito o multiplicador de cada una y la fórmula.
- La tabla de la derecha es el arreglo `ColorResistencia.values()`: el índice es a la vez el dígito y el exponente. Se resaltan los colores usados.
- Si el valor tiene más de dos dígitos significativos, avisa cómo queda marcado (por ejemplo 165 Ω → 160 Ω).
- Genera n resistencias aleatorias (10 a 1 000 000 000 Ω) y dibuja el circuito en serie o en paralelo con el total.

| Paralelo | Serie |
|---|---|
| ![Resistencia en paralelo](docs/capturas/01_resistencia_paralelo.png) | ![Resistencia en serie](docs/capturas/01_resistencia_serie.png) |

### 2. Carrito de compras (listas enlazadas)

- El catálogo es una `ListaProductos` y el carrito una lista de `NodoCarrito`; el carrito se dibuja nodo por nodo con su apuntador al siguiente y `null` al final.
- Buscar por ID o por nombre, agregar con cantidad (si el producto ya está, se suma al mismo nodo), seleccionar un nodo con clic y cambiar su cantidad, eliminar por selección, ID o nombre, vaciar y finalizar la compra (ticket con artículos y total).

![Carrito](docs/capturas/02_carrito.png)

### 3. Navegador web (pilas)

- Barra de direcciones con Back, Forward, Visitar y Exit, y una ventana de navegador que muestra la página actual (o un 404 si no está en el catálogo local).
- Las dos pilas (atrás y adelante, capacidad 5) se dibujan con su cima. Visitar vacía la pila adelante; si una pila se llena se descarta la página más antigua.

| Historial | Página inexistente |
|---|---|
| ![Navegador](docs/capturas/03_navegador.png) | ![404](docs/capturas/03_navegador_404.png) |

### 4. Cola de impresión (colas)

- Cinco computadoras, una cola de 6 lugares y una impresora. "Agregar trabajo" elige una PC al azar; también se puede hacer clic en una PC.
- Los trabajos entran por el final y "Imprimir" atiende el frente, con animación. Muestra "LLENA" y "VACÍA" cuando corresponde y el historial de impresos en orden de llegada.

| Cola con trabajos | Cola llena |
|---|---|
| ![Cola](docs/capturas/04_cola.png) | ![Cola llena](docs/capturas/04_cola_llena.png) |

### 5. Sistema de archivos (árbol binario de búsqueda)

- El árbol se dibuja con una columna por posición inorden, así que se lee en orden alfabético de izquierda a derecha. Directorios en amarillo; archivos con su extensión.
- Insertar valida las reglas: nombre no vacío, sin duplicados, archivo con extensión, directorio sin extensión, tamaño no negativo y nunca debajo de un archivo.
- Buscar resalta el camino que siguió la comparación desde la raíz.
- Eliminar aplica los tres casos del ABB (hoja, un hijo, dos hijos con sucesor inorden) y explica cuál se usó. La raíz no se puede eliminar.
- Recorridos inorden, preorden y postorden animados nodo por nodo.

| Búsqueda | Inorden | Eliminación (caso 3) |
|---|---|---|
| ![Búsqueda](docs/capturas/05_archivos_busqueda.png) | ![Inorden](docs/capturas/05_archivos_inorden.png) | ![Eliminar](docs/capturas/05_archivos_eliminar_caso3.png) |

### 6. Ruta mágica · Yucatán (grafos)

- Los 7 Pueblos Mágicos de Yucatán sobre un mapa esquemático (posición por latitud y longitud) y las 10 carreteras con sus km. El grafo se lee de `datos/pueblos_yucatan.txt`.
- Clic en un pueblo para el origen y en otro para el destino: Dijkstra calcula la ruta más corta, la resalta en verde y lista cada tramo y la distancia total.
- "Dijkstra paso a paso" anima el algoritmo: qué pueblo sale de la cola en cada paso y cómo cambia la tabla de distancias (tentativa o definitiva).

| Sisal → Espita (218 km) | Paso a paso |
|---|---|
| ![Ruta](docs/capturas/06_ruta_sisal_espita.png) | ![Paso a paso](docs/capturas/06_ruta_paso_a_paso.png) |

## Código y clase

Cada proyecto tiene dos vistas, que se cambian con los botones de arriba: **Demo interactiva** (la de siempre) y **Código y clase**. La segunda explica qué funciones usamos y cómo se relacionan con lo visto en clase (Brightspace › Contenido › Parcial 1 y Parcial 2):

- A la izquierda, las funciones del proyecto.
- Arriba a la derecha, el tema de clase y su material de Brightspace, y una explicación de cómo se relaciona el código con lo que vimos.
- Abajo, el código real del método (raw), con números de línea y la ruta del archivo. Se lee en el momento desde `src/`, así que siempre coincide con el programa que se ejecuta.

| # | Proyecto | Funciones explicadas | Tema de clase |
|---|---|---|---|
| 1 | Resistencia | `porIndice`, constructor de `Resistencia`, `generarResistencias`, `calcularTotal` (paralelo) | Parcial 1: 1. Arreglos y 4. Pilas |
| 2 | Carrito | `agregarProducto`, `eliminarPorId`, `calcularTotal` | Parcial 1: 2. Listas |
| 3 | Navegador | `apilar`, `desapilar`, `atras` | Parcial 1: 4. Pilas |
| 4 | Cola de impresión | `encolar`, `atender` | Parcial 1: 5. Colas |
| 5 | Sistema de archivos | `insertar`, `buscar`, `inorden`, `eliminar` | Parcial 2: 6. Árboles (y 3. Recursividad del Parcial 1) |
| 6 | Ruta mágica | `agregarCarretera`, `Dijkstra`, `getRuta`, `desdeLineas` | Parcial 2: 7. Grafos y El camino más corto |

| Sistema de archivos | Ruta mágica |
|---|---|
| ![Código y clase: árbol](docs/capturas/clase_05_archivos.png) | ![Código y clase: grafos](docs/capturas/clase_06_ruta.png) |

**Descargar en Windows:** baja el ZIP de https://github.com/diegoanahuac/EDA_ORDINARIO_5/archive/refs/heads/main.zip, extráelo (clic derecho › Extraer todo) y haz doble clic en `ejecutar.bat`, o ábrelo desde CMD con `cd` (ver [Desde la terminal de Windows](#desde-la-terminal-de-windows-cmd)). Necesitas el JDK 17 o superior. Con Git: `git clone https://github.com/diegoanahuac/EDA_ORDINARIO_5.git`.

Las referencias están en `src/dashboard/clase/CatalogoClase.java` (una lista por proyecto); para agregar una función basta con añadir otra `Referencia` con el archivo y el inicio de su firma.

## Estructura del repositorio

```
src/
├── dashboard/              ventana principal, tema visual, inicio y capturas
│   ├── proyectos/          una pantalla por proyecto (ProyectoResistencia, ProyectoCarrito, …)
│   └── clase/              pestaña "Código y clase": referencias a la clase y lector del código
├── resistencia/            proyecto 1: modelo, estructuras y vista originales
├── carrito/                proyecto 2: Producto, NodoProducto, ListaProductos, Carrito, …
├── navegador/              proyecto 3: modelo (Pila, Navegador, …), consola y ventana original
├── cola/                   proyecto 4: ColaImpresion
├── archivos/               proyecto 5: Nodo, ArbolArchivos, ventana original
└── rutamagica/             proyecto 6: Arista, Grafo, Dijkstra, RutaMagica
datos/pueblos_yucatan.txt   grafo de la ruta mágica
docs/documentacion/         documentación de cada proyecto (5 fases) en PDF
docs/capturas/              imágenes del dashboard
```

## Cambios hechos al integrar los proyectos

Las clases de cada proyecto se copiaron de su repositorio original y se les agregó un `package`. Solo se añadieron métodos que el dashboard necesitaba, sin quitar los que ya existían:

- `Carrito.obtenerItems()` y `ListaProductos.obtenerProductos()`: recorren la lista enlazada y regresan sus elementos para dibujarlos.
- `ColaImpresion`: `encolar`, `atender`, `getTrabajos`, `estaLlena` y `estaVacia` regresan el resultado en lugar de solo imprimirlo. Los métodos de consola se mantienen y ahora los usan.
- `ArbolArchivos.eliminar`: ahora cubre los tres casos que pide el enunciado. En el caso de dos hijos lo reemplaza el sucesor inorden; si el sucesor es un archivo (y por lo tanto no puede tener hijos) se usa el predecesor. También se agregaron `caminoBusqueda` y `altura`.
- `Grafo.desdeLineas` y `Dijkstra.getPasos`: permiten cargar el grafo sin archivo y mostrar el algoritmo paso a paso.

## Documentación

Cada proyecto tiene su documentación con las cinco fases (contextualización, requerimientos, diseño UML, codificación y pruebas) y una sección de integración de un agente de IA. Los PDF de `docs/documentacion/` se exportaron el 4 de diciembre de 2026 de los documentos del equipo en Google Docs, los mismos que enlaza el documento "Codigos" del equipo.

| # | Proyecto | PDF | Documento del equipo | Código original |
|---|---|---|---|---|
| 1 | Resistencia | [01_Resistencia.pdf](docs/documentacion/01_Resistencia.pdf) | [Google Docs](https://docs.google.com/document/d/17rqmYfV5xVHuLK88Uzoip_0Ieat7dNEQJUjLeW1Wu8U/edit?usp=sharing) | [resistencia_ord](https://github.com/diegoanahuac/resistencia_ord/tree/Resistencia_main) (rama `Resistencia_main`) |
| 2 | Carrito de compras | [02_Carrito_de_compras.pdf](docs/documentacion/02_Carrito_de_compras.pdf) | [Google Docs](https://docs.google.com/document/d/1A_P1R_ycjMwA8NWyCn1i-nEY6H44BR2MJwA6zCSXGjw/edit?usp=sharing) | [CarritoDeCompras](https://github.com/CosmicKringle/CarritoDeCompras) |
| 3 | Navegador web | [03_Navegador_web.pdf](docs/documentacion/03_Navegador_web.pdf) | [Google Docs](https://docs.google.com/document/d/1LpeEfb730S3YAVNxIoeZ-KCLQEl04xUcerMXxReTHmo/edit?usp=sharing) | [Navegador_Web_E5](https://github.com/diegoanahuac/Navegador_Web_E5) |
| 4 | Cola de impresión | [04_Cola_de_impresion.pdf](docs/documentacion/04_Cola_de_impresion.pdf) | [Google Docs](https://docs.google.com/document/d/1BmTzXMisYF5fR5yW5F9CBpj-7MgqyvDpNvTkOJdo5Sc/edit?usp=sharing) | [ColaImpresion](https://github.com/CosmicKringle/ColaImpresion) |
| 5 | Sistema de archivos | [05_Sistema_de_archivos.pdf](docs/documentacion/05_Sistema_de_archivos.pdf) | [Google Docs](https://docs.google.com/document/d/1THwalpFkRr4gUVW_XxGbrIg1WVedXAUyyrJewWbBTIk/edit?usp=sharing) | [SistemasdeArchivos](https://github.com/CosmicKringle/SistemasdeArchivos) |
| 6 | Ruta mágica · Yucatán | [06_Ruta_magica_Yucatan.pdf](docs/documentacion/06_Ruta_magica_Yucatan.pdf) | [Google Docs](https://docs.google.com/document/d/1jLT5_jLDvj77l84rDV-fGR6qZsQGk2Ey5uhs1w_OxFU/edit?usp=sharing) | [vectores/Ruta_Magica_Yucatan](https://github.com/diegoanahuac/vectores/tree/main/Ruta_Magica_Yucatan) (rama `main`; la versión con la que se integró el dashboard está en la rama [`ruta-magica-final`](https://github.com/diegoanahuac/vectores/tree/ruta-magica-final/Ruta_Magica_Yucatan)) |

Los documentos de Google Docs se pueden abrir sin iniciar sesión. El libro de eLibro que citan varias referencias pide la cuenta de la Anáhuac.

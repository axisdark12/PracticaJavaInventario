# 📦 Sistema de Gestión de Inventario

Un sistema de inventario desarrollado en Java que permite gestionar productos mediante un menú interactivo utilizando ArrayList para el almacenamiento de datos.

## 🚀 Características

- **Gestión completa de productos**: Crear, leer, actualizar y eliminar (CRUD)
- **Almacenamiento eficiente**: Uso de ArrayList para manejo dinámico de datos
- **Validación de entradas**: Control de errores y validación de datos
- **Interfaz intuitiva**: Menú interactivo fácil de usar
- **Búsqueda inteligente**: Búsqueda de productos por nombre (case-insensitive)

## 🛠️ Tecnologías Utilizadas

- **Java SE**: Lenguaje de programación
- **ArrayList**: Estructura de datos para almacenamiento
- **Scanner**: Para entrada de datos por consola
- **Manejo de excepciones**: Try-catch para control de errores

## 📋 Estructura del Proyecto

```
Inventario/
│
├── src/
│   └── com/
│       └── mycompany/
│           └── inventario/
│               ├── Inventario.java      # Clase principal con lógica del menú
│               └── Producto.java        # Clase que representa un producto
│
└── README.md
```

## 🎯 Funcionalidades

### 1. Agregar Producto
- Solicita nombre, precio y cantidad
- Valida que el precio sea mayor a 0
- Valida que la cantidad no sea negativa
- Añade el producto al ArrayList usando `almacen.add()`

### 2. Eliminar Producto
- Busca productos por nombre (no sensible a mayúsculas/minúsculas)
- Elimina el producto usando `almacen.remove()`
- Confirma la eliminación exitosa

### 3. Buscar Producto
- Busca en el inventario por nombre
- Muestra toda la información del producto encontrado
- Usa iteración con for-each para recorrer el ArrayList

### 4. Actualizar Producto
- Permite actualizar:
  - Solo el precio
  - Solo la cantidad
  - Ambos campos simultáneamente
- Mantiene las validaciones de datos

### 5. Salir
- Cierra la aplicación correctamente
- Libera recursos del Scanner

## 📊 Clase Producto

```java
class Producto {
    private String nombre;
    private double precio;
    private int cantidad;
    
    // Constructor
    public Producto(String nombre, double precio, int cantidad) {
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
    }
    
    // Getters y Setters
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    
    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }
    
    public int getCantidad() { return cantidad; }
    public void setCantidad(int cantidad) { this.cantidad = cantidad; }
}
```

## ⚙️ Instalación y Ejecución

### Requisitos Previos
- Java JDK 8 o superior
- IDE compatible con Java (Eclipse, IntelliJ, VS Code) o línea de comandos

### Compilación y Ejecución

1. **Clonar o descargar el proyecto**
2. **Compilar desde línea de comandos:**
   ```bash
   javac com/mycompany/inventario/*.java
   ```
3. **Ejecutar:**
   ```bash
   java com.mycompany.inventario.Inventario
   ```

### Ejecución en IDE
- Importar el proyecto en tu IDE favorito
- Ejecutar la clase `Inventario.java`

## 🎮 Uso del Sistema

Al ejecutar la aplicación, se mostrará un menú con las siguientes opciones:

```
--- MENÚ DE INVENTARIO ---
1. Agregar Producto
2. Eliminar Producto
3. Buscar Producto
4. Actualizar precio o cantidad
5. Salir
```

### Ejemplo de Flujo:

1. **Agregar un producto:**
   ```
   Ingresa el nombre: Laptop
   Ingresa el precio: 1500.99
   Ingresa la cantidad: 10
   Producto agregado exitosamente.
   ```

2. **Buscar un producto:**
   ```
   Ingresa el nombre del producto a buscar: laptop
   Producto encontrado:
   Nombre: Laptop
   Precio: 1500.99
   Cantidad: 10
   ```

3. **Actualizar un producto:**
   ```
   Ingresa el nombre del producto a actualizar: Laptop
   ¿Qué desea actualizar?
   1. Precio
   2. Cantidad
   3. Ambos
   Seleccione una opción: 1
   Ingrese el nuevo precio: 1399.99
   Precio actualizado exitosamente.
   ```

## 🔧 Métodos de ArrayList Utilizados

- `.add()`: Añadir elementos al inventario
- `.remove()`: Eliminar elementos del inventario
- `.get()`: Acceder a elementos específicos
- `.size()`: Obtener el tamaño del inventario
- **Iteración**: Uso de for-each para recorrer elementos

## 🛡️ Manejo de Errores

El sistema incluye robusto manejo de excepciones:

- **InputMismatchException**: Entradas incorrectas de tipo numérico
- **Validación personalizada**: Precios > 0, cantidades ≥ 0
- **Mensajes claros**: Información al usuario sobre errores
- **Limpieza de buffer**: Uso de `sc.nextLine()` después de errores

## 👥 Contribución

Las contribuciones son bienvenidas. Para contribuir:

1. Haz fork del proyecto
2. Crea una rama para tu feature (`git checkout -b feature/AmazingFeature`)
3. Commit tus cambios (`git commit -m 'Add some AmazingFeature'`)
4. Push a la rama (`git push origin feature/AmazingFeature`)
5. Abre un Pull Request

## 📝 Licencia

Este proyecto está bajo la Licencia MIT. Ver el archivo `LICENSE` para más detalles.

## 🤝 Soporte

Si encuentras algún problema o tienes sugerencias:

- Abre un issue en el repositorio
- Contacta al desarrollador: [andres.espinosa@itses.edu.mx]

---

**¡Gracias por usar el Sistema de Gestión de Inventario!** 🎉

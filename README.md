# Sistema de Gestión de Biblioteca - Reto S08 📚

**Estudiante:** [Tus Apellidos y Nombres]
**Curso:** Desarrollo de Sistemas / Programación
**Institución:** Valle Grande

## 🚀 Mejoras Implementadas

### 1. Interfaz de Usuario (Dashboard)
- Se implementó un **Menú Principal (MiniPaginaView)** con un diseño moderno utilizando `GridBagLayout`.
- Botones con efectos visuales (Hover) y esquemas de colores institucionales.
- Navegación fluida entre los módulos de Libros, Usuarios y Préstamos.

### 2. Módulo de Préstamos (Opción Editar)
- Se añadió la funcionalidad de **Edición de Registros**.
- **Cómo funciona:** 1. Se selecciona un registro de la tabla.
    2. Al pulsar "Editar", los datos se cargan automáticamente en los campos de texto.
    3. El botón "Agregar" se deshabilita para evitar duplicados, activando el botón "Actualizar".
    4. Una vez modificados, los cambios se envían al `PrestamoController` y se refresca la tabla.

### 3. Validaciones de Integridad
- Se implementó un método `validar()` en todas las vistas CRUD.
- Evita el registro de datos vacíos mediante alertas (`JOptionPane`).
- Control de selección: No se puede editar ni eliminar si no hay una fila seleccionada.

### 4. CRUD de Usuarios (Nuevo)
- Implementación completa del patrón **MVC** para la gestión de usuarios.
- Modelo: `Usuario.java` con encapsulamiento.
- Vista: `UsuarioCrudView.java` con tabla dinámica.
- Controlador: Gestión de lista en memoria.

## 🛠️ Tecnologías Usadas
- **Lenguaje:** Java 17 / 21
- **GUI:** Swing / AWT
- **Patrón de Diseño:** MVC (Modelo-Vista-Controlador)
- **IDE:** IntelliJ IDEA
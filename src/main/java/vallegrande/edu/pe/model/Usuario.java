package vallegrande.edu.pe.model;

/**
 * Clase Modelo para Usuario (Reto 6 del documento)
 */
public class Usuario {
    // 1. Atributos (Lo que el documento pide gestionar)
    private String dni;
    private String nombre;
    private String apellido;
    private String correo;

    // 2. Constructor Vacío (Importante para frameworks y flexibilidad)
    public Usuario() {
    }

    // 3. Constructor con Parámetros (Para crear el usuario rápido)
    public Usuario(String dni, String nombre, String apellido, String correo) {
        this.dni = dni;
        this.nombre = nombre;
        this.apellido = apellido;
        this.correo = correo;
    }

    // 4. Getters y Setters (Para que el Controller pueda leer y escribir datos)
    public String getDni() { return dni; }
    public void setDni(String dni) { this.dni = dni; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getApellido() { return apellido; }
    public void setApellido(String apellido) { this.apellido = apellido; }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }
}

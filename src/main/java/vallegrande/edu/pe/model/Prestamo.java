package vallegrande.edu.pe.model;

public class Prestamo {
    private String libro;
    private String usuario;
    private String fecha;

    public Prestamo(String libro, String usuario, String fecha) {
        this.libro = libro;
        this.usuario = usuario;
        this.fecha = fecha;
    }

    // --- GETTERS (Para leer los datos) ---
    public String getLibro() { return libro; }
    public String getUsuario() { return usuario; }
    public String getFecha() { return fecha; }

    // --- SETTERS (ESTO ES LO QUE TE FALTA PARA QUE EL CONTROLLER NO DE ERROR) ---
    public void setLibro(String libro) { this.libro = libro; }
    public void setUsuario(String usuario) { this.usuario = usuario; }
    public void setFecha(String fecha) { this.fecha = fecha; }
}
package vallegrande.edu.pe.controller;

import vallegrande.edu.pe.model.Prestamo;

import java.util.ArrayList;
import java.util.List;

public class PrestamoController {

    private List<Prestamo> lista = new ArrayList<>();

    public void agregar(String libro, String usuario, String fecha){
        lista.add(new Prestamo(libro, usuario, fecha));
    }

    public List<Prestamo> listar(){
        return lista;
    }

    public void eliminar(int index){
        lista.remove(index);
    }

    // ✏️ MÉTODO NUEVO PARA EL PUNTO 2 DEL DOCUMENTO
    public void editar(int index, String libro, String usuario, String fecha) {
        // Verificamos que el índice sea válido para evitar errores
        if (index >= 0 && index < lista.size()) {
            Prestamo p = lista.get(index);
            p.setLibro(libro);
            p.setUsuario(usuario);
            p.setFecha(fecha);
        }
    }
}
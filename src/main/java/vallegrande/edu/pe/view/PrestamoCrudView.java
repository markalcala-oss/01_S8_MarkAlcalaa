package vallegrande.edu.pe.view;

import vallegrande.edu.pe.controller.PrestamoController;
import vallegrande.edu.pe.model.Prestamo;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class PrestamoCrudView extends JFrame {

    private PrestamoController controller = new PrestamoController();
    private JTable tabla;
    private DefaultTableModel modelo;
    private JTextField txtLibro, txtUsuario, txtFecha;
    // Botones declarados como variables de clase para que los eventos puedan activarlos/desactivarlos
    private JButton btnAgregar, btnEliminar, btnVolver, btnEditar, btnActualizar;

    public PrestamoCrudView() {
        setTitle("Gestión de Préstamos - Biblioteca Valle Grande");
        setSize(800, 600); // Un poco más alto para que quepa todo bien
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // 🔵 HEADER (Sección Superior)
        JPanel header = new JPanel();
        header.setBackground(new Color(21, 67, 96));
        header.setPreferredSize(new Dimension(800, 50));
        JLabel titulo = new JLabel("📖 Módulo de Gestión de Préstamos");
        titulo.setForeground(Color.WHITE);
        titulo.setFont(new Font("Arial", Font.BOLD, 20));
        header.add(titulo);
        add(header, BorderLayout.NORTH);

        // ⚪ FORMULARIO (Sección de Entrada)
        JPanel formContainer = new JPanel(new BorderLayout());
        JPanel form = new JPanel(new GridLayout(2, 3, 10, 10));
        form.setBorder(BorderFactory.createTitledBorder("Datos del Registro"));
        form.setBackground(Color.WHITE);

        txtLibro = new JTextField();
        txtUsuario = new JTextField();
        txtFecha = new JTextField();

        form.add(new JLabel("Libro (Título/ID):"));
        form.add(new JLabel("Usuario (Nombre/DNI):"));
        form.add(new JLabel("Fecha (DD/MM/AAAA):"));

        form.add(txtLibro);
        form.add(txtUsuario);
        form.add(txtFecha);

        formContainer.add(form, BorderLayout.CENTER);
        add(formContainer, BorderLayout.BEFORE_FIRST_LINE);

        // 📋 TABLA (Sección Central)
        modelo = new DefaultTableModel(new String[]{"Libro", "Usuario", "Fecha"}, 0);
        tabla = new JTable(modelo);
        tabla.setRowHeight(25);
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        add(new JScrollPane(tabla), BorderLayout.CENTER);

        // 🔘 BOTONES (Sección Inferior)
        JPanel botones = new JPanel();
        botones.setBackground(new Color(240, 240, 240));

        btnAgregar = new JButton("➕ Agregar");
        btnEliminar = new JButton("🗑️ Eliminar");
        btnEditar = new JButton("✏️ Editar");
        btnActualizar = new JButton("💾 Actualizar");
        btnVolver = new JButton("⬅ Menú");

        btnActualizar.setEnabled(false); // Desactivado hasta que se presione Editar

        // Colores para resaltar
        btnAgregar.setBackground(new Color(40, 116, 166));
        btnAgregar.setForeground(Color.WHITE);
        btnEliminar.setBackground(new Color(192, 57, 43));
        btnEliminar.setForeground(Color.WHITE);
        btnActualizar.setBackground(new Color(39, 174, 96));
        btnActualizar.setForeground(Color.WHITE);

        botones.add(btnAgregar);
        botones.add(btnEditar);
        botones.add(btnActualizar);
        botones.add(btnEliminar);
        botones.add(btnVolver);

        add(botones, BorderLayout.SOUTH);

        // --- ⚡ EVENTOS ---

        // 1. Regresar al menú
        btnVolver.addActionListener(e -> {
            new MiniPaginaView().setVisible(true);
            dispose();
        });

        // 2. Agregar nuevo registro
        btnAgregar.addActionListener(e -> {
            if (validar()) {
                controller.agregar(txtLibro.getText(), txtUsuario.getText(), txtFecha.getText());
                limpiar();
                cargarTabla();
                JOptionPane.showMessageDialog(this, "Préstamo registrado.");
            }
        });

        // 3. Eliminar registro
        btnEliminar.addActionListener(e -> {
            int fila = tabla.getSelectedRow();
            if (fila >= 0) {
                int confirm = JOptionPane.showConfirmDialog(this, "¿Seguro que deseas eliminar?");
                if (confirm == JOptionPane.YES_OPTION) {
                    controller.eliminar(fila);
                    cargarTabla();
                }
            } else {
                JOptionPane.showMessageDialog(this, "Seleccione un registro de la tabla.");
            }
        });

        // 4. MODO EDICIÓN (Subir datos al form)
        btnEditar.addActionListener(e -> {
            int fila = tabla.getSelectedRow();
            if (fila >= 0) {
                txtLibro.setText(modelo.getValueAt(fila, 0).toString());
                txtUsuario.setText(modelo.getValueAt(fila, 1).toString());
                txtFecha.setText(modelo.getValueAt(fila, 2).toString());

                btnActualizar.setEnabled(true);
                btnAgregar.setEnabled(false);
                btnEditar.setEnabled(false);
                btnEliminar.setEnabled(false);
            } else {
                JOptionPane.showMessageDialog(this, "Seleccione la fila que desea editar.");
            }
        });

        // 5. ACTUALIZAR (Guardar cambios)
        btnActualizar.addActionListener(e -> {
            int fila = tabla.getSelectedRow();
            if (fila >= 0 && validar()) {
                // Actualizar en el controlador (Asegúrate de tener este método en tu Controller)
                controller.editar(fila, txtLibro.getText(), txtUsuario.getText(), txtFecha.getText());

                cargarTabla();
                limpiar();

                // Resetear interfaz
                btnActualizar.setEnabled(false);
                btnAgregar.setEnabled(true);
                btnEditar.setEnabled(true);
                btnEliminar.setEnabled(true);
                JOptionPane.showMessageDialog(this, "Registro actualizado con éxito.");
            }
        });
    }

    // --- MÉTODOS AUXILIARES ---
    private boolean validar() {
        if (txtLibro.getText().isEmpty() || txtUsuario.getText().isEmpty() || txtFecha.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Todos los campos son obligatorios.");
            return false;
        }
        return true;
    }

    private void limpiar() {
        txtLibro.setText("");
        txtUsuario.setText("");
        txtFecha.setText("");
        tabla.clearSelection();
    }

    private void cargarTabla() {
        modelo.setRowCount(0);
        for (Prestamo p : controller.listar()) {
            modelo.addRow(new Object[]{p.getLibro(), p.getUsuario(), p.getFecha()});
        }
    }
}
package vallegrande.edu.pe.view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class UsuarioCrudView extends JFrame {
    // Componentes que usaremos (los ponemos aquí para que sean accesibles en toda la clase)
    private JTextField txtDni, txtNombre, txtApellido, txtCorreo;
    private JButton btnGuardar, btnEliminar, btnNuevo, btnVolver;
    private JTable tablaUsuarios;
    private DefaultTableModel modeloTabla;

    public UsuarioCrudView() {
        // 1. Configuración de la ventana
        setTitle("Gestión de Usuarios - Biblioteca Valle Grande");
        setSize(800, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Panel Principal
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(Color.WHITE);

        // 🔵 TITULO
        JLabel titulo = new JLabel("Módulo de Gestión de Usuarios", SwingConstants.CENTER);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 22));
        titulo.setForeground(Color.WHITE);
        titulo.setOpaque(true);
        titulo.setBackground(new Color(23, 32, 42));
        titulo.setPreferredSize(new Dimension(800, 60));
        mainPanel.add(titulo, BorderLayout.NORTH);

        // ⚪ FORMULARIO (Panel Izquierdo)
        JPanel panelForm = new JPanel(new GridLayout(6, 2, 10, 15));
        panelForm.setBackground(Color.WHITE);
        panelForm.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder("Datos del Usuario"),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)));

        txtDni = new JTextField();
        txtNombre = new JTextField();
        txtApellido = new JTextField();
        txtCorreo = new JTextField();

        panelForm.add(new JLabel("DNI:"));
        panelForm.add(txtDni);
        panelForm.add(new JLabel("Nombre:"));
        panelForm.add(txtNombre);
        panelForm.add(new JLabel("Apellidos:"));
        panelForm.add(txtApellido);
        panelForm.add(new JLabel("Correo:"));
        panelForm.add(txtCorreo);

        btnNuevo = new JButton("Nuevo");
        btnGuardar = new JButton("Guardar");
        btnGuardar.setBackground(new Color(39, 174, 96));
        btnGuardar.setForeground(Color.WHITE);

        panelForm.add(btnNuevo);
        panelForm.add(btnGuardar);

        // 📊 TABLA (Panel Derecho)
        String[] columnas = {"DNI", "Nombre", "Apellidos", "Correo"};
        modeloTabla = new DefaultTableModel(columnas, 0);
        tablaUsuarios = new JTable(modeloTabla);
        JScrollPane scrollTabla = new JScrollPane(tablaUsuarios);

        // Organizar Centro
        JPanel panelCentro = new JPanel(new GridLayout(1, 2, 20, 0));
        panelCentro.setBackground(Color.WHITE);
        panelCentro.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        panelCentro.add(panelForm);
        panelCentro.add(scrollTabla);
        mainPanel.add(panelCentro, BorderLayout.CENTER);

        // 🔽 FOOTER (Botones de acción inferior)
        JPanel footer = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        btnVolver = new JButton("Volver al Menú");
        btnEliminar = new JButton("Eliminar Seleccionado");
        btnEliminar.setBackground(new Color(192, 57, 43));
        btnEliminar.setForeground(Color.WHITE);

        footer.add(btnEliminar);
        footer.add(btnVolver);
        mainPanel.add(footer, BorderLayout.SOUTH);

        // --- EVENTOS ---
        btnVolver.addActionListener(e -> {
            new MiniPaginaView().setVisible(true);
            dispose();
        });

        // --- EVENTO GUARDAR (Lógica para el Reto 6) ---
        btnGuardar.addActionListener(e -> {
            // 1. Capturamos los datos de los cuadritos de texto
            String dni = txtDni.getText();
            String nom = txtNombre.getText();
            String ape = txtApellido.getText();
            String cor = txtCorreo.getText();

            // 2. VALIDACIÓN (Punto 3 del documento: "Asegurar integridad")
            if (dni.isEmpty() || nom.isEmpty() || ape.isEmpty() || cor.isEmpty()) {
                JOptionPane.showMessageDialog(this, "¡Oye! No dejes campos vacíos", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // 3. Agregamos los datos a la tabla
            Object[] fila = {dni, nom, ape, cor};
            modeloTabla.addRow(fila);

            // 4. Limpiamos los campos para el siguiente registro
            txtDni.setText("");
            txtNombre.setText("");
            txtApellido.setText("");
            txtCorreo.setText("");

            JOptionPane.showMessageDialog(this, "Usuario guardado con éxito 🚀");
        });

        // --- EVENTO ELIMINAR ---
        btnEliminar.addActionListener(e -> {
            int filaSeleccionada = tablaUsuarios.getSelectedRow();
            if (filaSeleccionada >= 0) {
                modeloTabla.removeRow(filaSeleccionada);
                JOptionPane.showMessageDialog(this, "Usuario eliminado");
            } else {
                JOptionPane.showMessageDialog(this, "Selecciona una fila primero");
            }
        });

        add(mainPanel);
    }
}
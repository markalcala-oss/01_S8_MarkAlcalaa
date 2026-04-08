package vallegrande.edu.pe.view;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class MiniPaginaView extends JFrame {

    public MiniPaginaView() {
        // --- CONFIGURACIÓN BASE ---
        setTitle("Sistema de Biblioteca - Portal Principal");
        setSize(850, 550);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panelPrincipal = new JPanel(new BorderLayout());

        // 🔵 HEADER (Mejorado con Logo)
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(21, 67, 96));
        header.setPreferredSize(new Dimension(850, 100));
        header.setBorder(new EmptyBorder(10, 30, 10, 30));

        JLabel titulo = new JLabel("📚 Sistema de Biblioteca");
        titulo.setForeground(Color.WHITE);
        titulo.setFont(new Font("Arial", Font.BOLD, 26));

        JLabel subtituloHeader = new JLabel("Valle Grande - Gestión Académica");
        subtituloHeader.setForeground(new Color(212, 230, 241));
        subtituloHeader.setFont(new Font("Arial", Font.ITALIC, 14));

        JPanel textoHeader = new JPanel(new GridLayout(2, 1));
        textoHeader.setOpaque(false);
        textoHeader.add(titulo);
        textoHeader.add(subtituloHeader);

        header.add(textoHeader, BorderLayout.WEST);

        // ⚪ CENTRO (Dashboard de Botones)
        JPanel centro = new JPanel(new GridBagLayout());
        centro.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(20, 20, 20, 20);

        // Creamos los botones con el estilo nuevo
        JButton btnLibros = crearBotonMenu("Libros", "📚", new Color(40, 116, 166));
        JButton btnPrestamos = crearBotonMenu("Préstamos", "📖", new Color(52, 152, 219));
        JButton btnUsuarios = crearBotonMenu("Usuarios", "👤", new Color(39, 174, 96));

        // EVENTOS (Respetando tus nombres de vistas)
        btnLibros.addActionListener(e -> {
            new LibroCrudView().setVisible(true);
            dispose();
        });

        btnPrestamos.addActionListener(e -> {
            new PrestamoCrudView().setVisible(true);
            dispose();
        });

        btnUsuarios.addActionListener(e -> {
            new UsuarioCrudView().setVisible(true);
            dispose();
        });

        // Posicionamiento en el grid
        gbc.gridx = 0; centro.add(btnLibros, gbc);
        gbc.gridx = 1; centro.add(btnPrestamos, gbc);
        gbc.gridx = 2; centro.add(btnUsuarios, gbc);

        // 🔽 FOOTER
        JPanel footer = new JPanel();
        footer.setBackground(new Color(240, 240, 240));
        footer.add(new JLabel("© 2026 Sistema de Biblioteca - Reto S08"));

        // AGREGAR AL PANEL PRINCIPAL
        panelPrincipal.add(header, BorderLayout.NORTH);
        panelPrincipal.add(centro, BorderLayout.CENTER);
        panelPrincipal.add(footer, BorderLayout.SOUTH);

        add(panelPrincipal);
    }

    // --- MÉTODO PARA LOS BOTONES (No cambies nada aquí) ---
    private JButton crearBotonMenu(String texto, String icono, Color colorOriginal) {
        JButton boton = new JButton("<html><center><font size='10'>" + icono + "</font><br><br>" + texto + "</center></html>");
        boton.setPreferredSize(new Dimension(200, 180));
        boton.setBackground(colorOriginal);
        boton.setForeground(Color.WHITE);
        boton.setFont(new Font("Arial", Font.BOLD, 16));
        boton.setFocusPainted(false);
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        boton.setBorder(BorderFactory.createLineBorder(colorOriginal.darker(), 2));

        boton.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                boton.setBackground(colorOriginal.brighter());
            }
            public void mouseExited(MouseEvent e) {
                boton.setBackground(colorOriginal);
            }
        });
        return boton;
    }
}
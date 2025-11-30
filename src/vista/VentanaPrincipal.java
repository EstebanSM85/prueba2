package vista;

import javax.swing.*;
import java.awt.*;

public class VentanaPrincipal extends JFrame {
    public JTable tabla;
    public JTextField txtNombre, txtApellidos, txtEmail, txtBuscar;
    public JButton btnCargar, btnAgregar, btnModificar, btnEliminar, btnBuscar;

    public VentanaPrincipal() {
        setTitle("Gestión de Clientes");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        tabla = new JTable();
        JScrollPane scroll = new JScrollPane(tabla);

        JPanel panelForm = new JPanel(new GridLayout(4, 2));
        panelForm.add(new JLabel("Nombre:"));
        txtNombre = new JTextField();
        panelForm.add(txtNombre);

        panelForm.add(new JLabel("Apellidos:"));
        txtApellidos = new JTextField();
        panelForm.add(txtApellidos);

        panelForm.add(new JLabel("Email:"));
        txtEmail = new JTextField();
        panelForm.add(txtEmail);

        panelForm.add(new JLabel("Buscar por nombre:"));
        txtBuscar = new JTextField();
        panelForm.add(txtBuscar);

        JPanel panelBotones = new JPanel(new FlowLayout());
        btnCargar = new JButton("Cargar datos");
        btnAgregar = new JButton("Añadir cliente");
        btnModificar = new JButton("Modificar cliente");
        btnEliminar = new JButton("Eliminar cliente");
        btnBuscar = new JButton("Buscar");

        panelBotones.add(btnCargar);
        panelBotones.add(btnAgregar);
        panelBotones.add(btnModificar);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnBuscar);

        setLayout(new BorderLayout());
        add(scroll, BorderLayout.CENTER);
        add(panelForm, BorderLayout.NORTH);
        add(panelBotones, BorderLayout.SOUTH);
    }
}
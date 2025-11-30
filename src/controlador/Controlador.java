package controlador;

import modelo.Cliente;
import modelo.ClienteDAO;
import vista.VentanaPrincipal;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class Controlador {
    private final VentanaPrincipal vista;
    private final ClienteDAO dao;

    public Controlador(VentanaPrincipal vista, ClienteDAO dao) {
        this.vista = vista;
        this.dao = dao;
        iniciarEventos();
    }

    private void iniciarEventos() {
        vista.btnCargar.addActionListener(e -> cargarTabla(dao.obtenerClientes()));
        vista.btnAgregar.addActionListener(e -> agregarCliente());
        vista.btnEliminar.addActionListener(e -> eliminarCliente());
        vista.btnModificar.addActionListener(e -> modificarCliente());
        vista.btnBuscar.addActionListener(e -> buscarCliente());
        vista.tabla.getSelectionModel().addListSelectionListener(e -> sincronizarSeleccion());
    }

    private void cargarTabla(List<Cliente> lista) {
        DefaultTableModel modelo = new DefaultTableModel(new String[] { "ID", "Nombre", "Apellidos", "Email" }, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        for (Cliente c : lista) {
            modelo.addRow(new Object[] { c.getId(), c.getNombre(), c.getApellidos(), c.getEmail() });
        }
        vista.tabla.setModel(modelo);
        vista.tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
    }

    private void agregarCliente() {
        String nombre = vista.txtNombre.getText().trim();
        String apellidos = vista.txtApellidos.getText().trim();
        String email = vista.txtEmail.getText().trim();

        if (nombre.isEmpty() || apellidos.isEmpty() || email.isEmpty()) {
            JOptionPane.showMessageDialog(vista, "Todos los campos son obligatorios.", "Aviso",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }
        dao.insertarCliente(new Cliente(nombre, apellidos, email));
        cargarTabla(dao.obtenerClientes());
        limpiarCampos();
        JOptionPane.showMessageDialog(vista, "Cliente añadido correctamente.", "Información",
                JOptionPane.INFORMATION_MESSAGE);
    }

    private void eliminarCliente() {
        int fila = vista.tabla.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(vista, "Selecciona una fila para eliminar.", "Aviso",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }
        int id = Integer.parseInt(vista.tabla.getValueAt(fila, 0).toString());
        int confirm = JOptionPane.showConfirmDialog(vista, "¿Eliminar cliente con ID " + id + "?", "Confirmar",
                JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            dao.eliminarCliente(id);
            cargarTabla(dao.obtenerClientes());
            limpiarCampos();
            JOptionPane.showMessageDialog(vista, "Cliente eliminado.", "Información", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void modificarCliente() {
        int fila = vista.tabla.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(vista, "Selecciona una fila para modificar.", "Aviso",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }
        String nombre = vista.txtNombre.getText().trim();
        String apellidos = vista.txtApellidos.getText().trim();
        String email = vista.txtEmail.getText().trim();
        if (nombre.isEmpty() || apellidos.isEmpty() || email.isEmpty()) {
            JOptionPane.showMessageDialog(vista, "Todos los campos son obligatorios.", "Aviso",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }
        int id = Integer.parseInt(vista.tabla.getValueAt(fila, 0).toString());
        dao.modificarCliente(new Cliente(id, nombre, apellidos, email));
        cargarTabla(dao.obtenerClientes());
        JOptionPane.showMessageDialog(vista, "Cliente modificado.", "Información", JOptionPane.INFORMATION_MESSAGE);
    }

    private void buscarCliente() {
        String criterio = vista.txtBuscar.getText().trim();
        if (criterio.isEmpty()) {
            JOptionPane.showMessageDialog(vista, "Introduce un nombre para buscar.", "Aviso",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }
        List<Cliente> resultados = dao.buscarPorNombre(criterio);
        if (resultados.isEmpty()) {
            JOptionPane.showMessageDialog(vista, "No se encontraron coincidencias.", "Información",
                    JOptionPane.INFORMATION_MESSAGE);
            cargarTabla(dao.obtenerClientes());
        } else {
            cargarTabla(resultados);
        }
    }

    private void sincronizarSeleccion() {
        int fila = vista.tabla.getSelectedRow();
        if (fila != -1) {
            vista.txtNombre.setText(vista.tabla.getValueAt(fila, 1).toString());
            vista.txtApellidos.setText(vista.tabla.getValueAt(fila, 2).toString());
            vista.txtEmail.setText(vista.tabla.getValueAt(fila, 3).toString());
        }
    }

    private void limpiarCampos() {
        vista.txtNombre.setText("");
        vista.txtApellidos.setText("");
        vista.txtEmail.setText("");
        vista.txtBuscar.setText("");
    }
}
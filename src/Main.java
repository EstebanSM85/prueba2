import modelo.ConexionBD;
import modelo.ClienteDAO;
import vista.VentanaPrincipal;
import controlador.Controlador;

import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        // Inicializa la base de datos y tablas
        ConexionBD.inicializarBD();

        // Arranca la interfaz en el hilo de eventos de Swing
        SwingUtilities.invokeLater(() -> {
            VentanaPrincipal vista = new VentanaPrincipal();
            ClienteDAO dao = new ClienteDAO();
            new Controlador(vista, dao);
            vista.setVisible(true);
        });
    }
}
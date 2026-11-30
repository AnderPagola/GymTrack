package main;

import javax.swing.SwingUtilities;
import db.GestorBD;
import gui.VentanaInicio;
import java.sql.SQLException;

public class MainPrincipal {

	public static void main(String[] args) {

        try {
            GestorBD.inicializarBD();
        } catch (SQLException e) {
            e.printStackTrace();
            return;
        }

        SwingUtilities.invokeLater(() -> new VentanaInicio());
    }
}

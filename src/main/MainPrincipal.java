package main;

import java.sql.SQLException;

import javax.swing.InputMap;
import javax.swing.KeyStroke;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

import db.GestorBD;
import gui.VentanaBienvenida;

public class MainPrincipal {

    public static void main(String[] args) {

        try {
            GestorBD.inicializarBD();
        } catch (SQLException e) {
            e.printStackTrace();
            return;
        }
        
        SwingUtilities.invokeLater(() -> {

            // Desactivar la activación de botones mediante el espacio
            InputMap mapaBotones = (InputMap) UIManager.get(
                    "Button.focusInputMap");

            if (mapaBotones != null) {

                mapaBotones.remove(
                        KeyStroke.getKeyStroke("pressed SPACE"));

                mapaBotones.remove(
                        KeyStroke.getKeyStroke("released SPACE"));
            }

            // Abrir la ventana de bienvenida
            new VentanaBienvenida();
        });

    
    }
}

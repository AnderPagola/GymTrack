package main;

import java.sql.SQLException;

import javax.swing.SwingUtilities;

import db.GestorBD;
import gui.VentanaInicio;

public class MainPrincipal {

    public static void main(String[] args) {

//        try {
//            GestorBD.inicializarBD();
//        } catch (SQLException e) {
//            e.printStackTrace();
//            return;
//        }

        SwingUtilities.invokeLater(() -> new VentanaInicio());
    }
}

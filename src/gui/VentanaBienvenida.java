package gui;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

import domain.Colores;
import domain.Recursos;

public class VentanaBienvenida extends JFrame{
	
	private static final long serialVersionUID = 1L;

    public VentanaBienvenida() {

        // Configuración de la ventana
        setTitle("Bienvenido a GymTrack");
        setSize(450, 350);
        setResizable(false);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // Panel principal
        JPanel panelPrincipal = new JPanel(new BorderLayout(15, 15));

        panelPrincipal.setBorder(
                BorderFactory.createEmptyBorder(15, 25, 25, 25));

        setContentPane(panelPrincipal);

        // Panel superior con el reloj y el título
        JPanel panelSuperior = new JPanel(new BorderLayout(10, 10));

        JLabel reloj = Recursos.crearReloj();

        JLabel titulo = new JLabel("GYMTRACK", SwingConstants.CENTER);

        titulo.setFont(new Font("Arial", Font.BOLD, 32));

        panelSuperior.add(reloj, BorderLayout.NORTH);
        panelSuperior.add(titulo, BorderLayout.CENTER);

        // Panel central
        JPanel panelCentro = new JPanel(new GridLayout(3, 1, 10, 15));

        JLabel pregunta = new JLabel(
                "¿Qué deseas hacer?", SwingConstants.CENTER);

        pregunta.setFont(new Font("Arial", Font.BOLD, 18));

        // Botones de registro e inicio de sesión
        JButton btnRegistrar = new JButton("Registrarse");
        JButton btnIniciarSesion = new JButton("Iniciar sesión");

        btnRegistrar.setFont(new Font("Arial", Font.BOLD, 16));
        btnIniciarSesion.setFont(new Font("Arial", Font.BOLD, 16));

        btnRegistrar.setFocusPainted(false);
        btnIniciarSesion.setFocusPainted(false);

        // Abrir la ventana de registro
        btnRegistrar.addActionListener(e -> {

            new VentanaRegistroUsuario();
            dispose();
        });

        // Abrir la ventana de inicio de sesión
        btnIniciarSesion.addActionListener(e -> {

            new VentanaInicio();
            dispose();
        });

        // Añadir los componentes
        panelCentro.add(pregunta);
        panelCentro.add(btnRegistrar);
        panelCentro.add(btnIniciarSesion);

        panelPrincipal.add(panelSuperior, BorderLayout.NORTH);
        panelPrincipal.add(panelCentro, BorderLayout.CENTER);

        // Aplicar el estilo de GymTrack
        EstiloProgreso.aplicar(getContentPane());

        titulo.setForeground(Colores.DORADO.getColor());
        reloj.setForeground(Colores.DORADO.getColor());

        Recursos.configurarAtajoCerrar(this);

        setVisible(true);
    }
	

}

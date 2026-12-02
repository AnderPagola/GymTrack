package gui;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

import domain.Colores;
import domain.Recursos;
import db.GestorBD;
import domain.Usuario;
import java.sql.SQLException;
import java.security.GeneralSecurityException;
import java.util.Arrays;

public class VentanaInicio extends JFrame {

    private JTextField txtUsuario;
    private JPasswordField txtContrasena;
    private JButton btnIniciarSesion;

    public VentanaInicio() {

        setTitle("Inicio de Sesión");
        setSize(400, 290);
        setResizable(false);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
        
        JPanel panelTodo = new JPanel();
        panelTodo.setLayout(new BorderLayout());
        panelTodo.setBackground(Colores.NEGRO_CARBON.getColor());
        add(panelTodo, BorderLayout.CENTER);

        // Título
        JLabel lblTitulo = new JLabel("INICIO DE SESIÓN");
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 22));
        lblTitulo.setForeground(Colores.BLANCO_CALIDO.getColor());


        // Panel central
        JPanel panelFormulario = new JPanel();
        panelFormulario.setLayout(new GridLayout(2, 2, 10, 10));
        panelFormulario.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        panelFormulario.setBackground(Colores.NEGRO_CARBON.getColor());

        JLabel labelUsuario = new JLabel("Usuario:");
        labelUsuario.setForeground(Colores.BLANCO_CALIDO.getColor());
        panelFormulario.add(labelUsuario);
        txtUsuario = new JTextField();
        panelFormulario.add(txtUsuario);

        JLabel labelContraseña = new JLabel("Contraseña:");
        labelContraseña.setForeground(Colores.BLANCO_CALIDO.getColor());
        panelFormulario.add(labelContraseña);
        txtContrasena = new JPasswordField();
        panelFormulario.add(txtContrasena);

        // Botón
        btnIniciarSesion = new JButton("Iniciar Sesión");
        btnIniciarSesion.setBackground(Colores.DORADO.getColor());

        // Crear el panel superior
        JPanel panelSuperior = new JPanel(new BorderLayout());
        panelSuperior.setBackground(Colores.NEGRO_CARBON.getColor());

        // Crear el reloj digital
        JLabel reloj = Recursos.crearReloj();
        reloj.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 20));

        // Añadir el reloj arriba y el título debajo
        panelSuperior.add(reloj, BorderLayout.NORTH);
        panelSuperior.add(lblTitulo, BorderLayout.CENTER);

        // Organización de la ventana
        panelTodo.add(panelSuperior, BorderLayout.NORTH);
        panelTodo.add(panelFormulario, BorderLayout.CENTER);
        
        // Crear el botón para volver a la bienvenida
        JButton btnVolver = new JButton("Volver");
        btnVolver.setBackground(Colores.DORADO.getColor());

        // Crear un panel para los dos botones
        JPanel panelBotones = new JPanel(new GridLayout(1, 2, 10, 10));
        panelBotones.setBackground(Colores.NEGRO_CARBON.getColor());

        panelBotones.add(btnVolver);
        panelBotones.add(btnIniciarSesion);

        panelTodo.add(panelBotones, BorderLayout.SOUTH);

        // Volver a la ventana de bienvenida
        btnVolver.addActionListener(e -> {
            new VentanaBienvenida();
            dispose();
        });
        
        
     // Comprobar las credenciales al pulsar el botón
        btnIniciarSesion.addActionListener(e -> iniciarSesion());

        // Permitir iniciar sesión pulsando Enter
        getRootPane().setDefaultButton(btnIniciarSesion);

        setVisible(true);
        Recursos.configurarAtajoCerrar(this);
    }
    
 // Comprobar las credenciales mediante la base de datos
    private void iniciarSesion() {

        String nombreUsuario = txtUsuario.getText().trim();
        char[] contrasena = txtContrasena.getPassword();

        try {

            // Comprobar que los campos están rellenos
            if (nombreUsuario.isEmpty() || contrasena.length == 0) {
                JOptionPane.showMessageDialog(this,
                        "Debes rellenar todos los campos.",
                        "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Buscar y autenticar al usuario en SQLite
            Usuario usuario = GestorBD.iniciarSesion(
                    nombreUsuario, contrasena);
            
            // Comprobar si las credenciales son correctas
            if (usuario != null) {
                VentanaPrincipal ventana = new VentanaPrincipal();
                ventana.setVisible(true);
                dispose();

            } else {
                JOptionPane.showMessageDialog(this,
                        "Usuario o contraseña incorrectos.",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }

        } catch (SQLException | GeneralSecurityException ex) {
            JOptionPane.showMessageDialog(this,
                    "No se ha podido iniciar sesión.\n"
                    + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);

        } finally {
            Arrays.fill(contrasena, '\0');
            txtContrasena.setText("");
        }
    }
    
    
    
    
    
}
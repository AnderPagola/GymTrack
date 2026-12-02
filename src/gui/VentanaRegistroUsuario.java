package gui;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.security.GeneralSecurityException;
import java.sql.SQLException;
import java.util.Arrays;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

import db.GestorBD;
import domain.Colores;
import domain.Recursos;

public class VentanaRegistroUsuario extends JFrame{
	
	 private static final long serialVersionUID = 1L;

	    // Campos del formulario
	    private JTextField txtUsuario;
	    private JPasswordField txtContrasena;
	    private JPasswordField txtConfirmarContrasena;

	    public VentanaRegistroUsuario() {

	        // Configuración de la ventana
	        setTitle("Registro de usuario");
	        setSize(500, 350);
	        setResizable(false);
	        setLocationRelativeTo(null);
	        setDefaultCloseOperation(EXIT_ON_CLOSE);

	        // Panel principal
	        JPanel panelPrincipal = new JPanel(new BorderLayout(15, 15));

	        panelPrincipal.setBorder(
	                BorderFactory.createEmptyBorder(15, 20, 20, 20));

	        setContentPane(panelPrincipal);

	        // Panel superior
	        JPanel panelSuperior = new JPanel(new BorderLayout(10, 10));

	        JLabel reloj = Recursos.crearReloj();

	        JLabel titulo = new JLabel(
	                "CREAR CUENTA", SwingConstants.CENTER);

	        titulo.setFont(new Font("Arial", Font.BOLD, 24));

	        panelSuperior.add(reloj, BorderLayout.NORTH);
	        panelSuperior.add(titulo, BorderLayout.CENTER);

	        // Formulario de registro
	        JPanel panelFormulario = new JPanel(
	                new GridLayout(3, 2, 10, 15));

	        txtUsuario = new JTextField();
	        txtContrasena = new JPasswordField();
	        txtConfirmarContrasena = new JPasswordField();

	        panelFormulario.add(new JLabel("Nombre de usuario:"));
	        panelFormulario.add(txtUsuario);

	        panelFormulario.add(new JLabel("Contraseña:"));
	        panelFormulario.add(txtContrasena);

	        panelFormulario.add(new JLabel("Confirmar contraseña:"));
	        panelFormulario.add(txtConfirmarContrasena);

	        // Panel inferior con los botones
	        JPanel panelBotones = new JPanel(new GridLayout(1, 2, 15, 10));

	        JButton btnVolver = new JButton("Volver");
	        JButton btnRegistrar = new JButton("Crear cuenta");

	        btnVolver.setFocusPainted(false);
	        btnRegistrar.setFocusPainted(false);

	        // Volver a la ventana de bienvenida
	        btnVolver.addActionListener(e -> {

	            new VentanaBienvenida();
	            dispose();
	        });

	        // Registrar al usuario
	        btnRegistrar.addActionListener(e -> registrarUsuario());

	        panelBotones.add(btnVolver);
	        panelBotones.add(btnRegistrar);

	        // Organizar los paneles
	        panelPrincipal.add(panelSuperior, BorderLayout.NORTH);
	        panelPrincipal.add(panelFormulario, BorderLayout.CENTER);
	        panelPrincipal.add(panelBotones, BorderLayout.SOUTH);

	        // Aplicar el estilo de GymTrack
	        EstiloProgreso.aplicar(getContentPane());

	        titulo.setForeground(Colores.DORADO.getColor());
	        reloj.setForeground(Colores.DORADO.getColor());

	        // Permitir registrar pulsando Enter
	        getRootPane().setDefaultButton(btnRegistrar);

	        Recursos.configurarAtajoCerrar(this);

	        setVisible(true);
	    }

	    // Método para registrar una nueva cuenta
	    private void registrarUsuario() {

	        String usuario = txtUsuario.getText().trim();

	        char[] contrasena = txtContrasena.getPassword();

	        char[] confirmarContrasena =
	                txtConfirmarContrasena.getPassword();

	        try {

	            // Comprobar que todos los campos están rellenos
	            if (usuario.isEmpty() || contrasena.length == 0
	                    || confirmarContrasena.length == 0) {

	                JOptionPane.showMessageDialog(this,
	                        "Debes rellenar todos los campos.",
	                        "Error", JOptionPane.ERROR_MESSAGE);

	                return;
	            }

	            // Comprobar la longitud de la contraseña
	            if (contrasena.length < 8) {

	                JOptionPane.showMessageDialog(this,
	                        "La contraseña debe tener al menos 8 caracteres.",
	                        "Error", JOptionPane.ERROR_MESSAGE);

	                return;
	            }

	            // Comprobar que ambas contraseñas coinciden
	            if (!Arrays.equals(contrasena, confirmarContrasena)) {

	                JOptionPane.showMessageDialog(this,
	                        "Las contraseñas no coinciden.",
	                        "Error", JOptionPane.ERROR_MESSAGE);

	                return;
	            }

	            // Guardar la cuenta en SQLite
	            boolean registrado = GestorBD.registrarUsuario(
	                    usuario, contrasena);

	            if (registrado) {

	                JOptionPane.showMessageDialog(this,
	                        "Cuenta creada correctamente.\n"
	                        + "Ya puedes iniciar sesión.",
	                        "Registro completado",
	                        JOptionPane.INFORMATION_MESSAGE);

	                // Abrir la ventana de inicio de sesión
	                new VentanaInicio();
	                dispose();

	            } else {

	                // El nombre de usuario ya está registrado
	                JOptionPane.showMessageDialog(this,
	                        "Ese nombre de usuario ya existe.",
	                        "Error", JOptionPane.ERROR_MESSAGE);
	            }

	        } catch (SQLException | GeneralSecurityException ex) {

	            JOptionPane.showMessageDialog(this,
	                    "No se ha podido crear la cuenta.\n"
	                    + ex.getMessage(),
	                    "Error", JOptionPane.ERROR_MESSAGE);

	        } finally {

	            // Limpiar las contraseñas de los arrays
	            Arrays.fill(contrasena, '\0');
	            Arrays.fill(confirmarContrasena, '\0');

	            txtContrasena.setText("");
	            txtConfirmarContrasena.setText("");
	        }
	    }

}

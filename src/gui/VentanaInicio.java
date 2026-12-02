package gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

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
        txtUsuario.addKeyListener(keyAdapter);
        panelFormulario.add(txtUsuario);

        JLabel labelContraseña = new JLabel("Contraseña:");
        labelContraseña.setForeground(Colores.BLANCO_CALIDO.getColor());
        panelFormulario.add(labelContraseña);
        txtContrasena = new JPasswordField();
        txtContrasena.addKeyListener(keyAdapter);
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
        panelTodo.add(btnIniciarSesion, BorderLayout.SOUTH);
        
        btnIniciarSesion.addActionListener(e-> {
        	
        	String usuario = txtUsuario.getText();
            String contra = String.valueOf(txtContrasena.getPassword());

            if (usuario.trim().isEmpty() || contra.trim().isEmpty()) {
                JOptionPane.showMessageDialog(
                        this,
                        "Debes rellenar todos los campos",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
        	}else if (usuario.equals("1234")&& contra.equals("1234")){
        		VentanaPrincipal v2=new VentanaPrincipal();
    			this.dispose();
    			v2.setVisible(true);
        	}else {
        		JOptionPane.showMessageDialog(this, "Usuario o contraseña incorrectos (usuario:1234,,contraseña:1234) ", "Error",JOptionPane.ERROR_MESSAGE);
        	}
        });

        setVisible(true);
        Recursos.configurarAtajoCerrar(this);
    }
    
    KeyAdapter keyAdapter = new KeyAdapter() {
        @Override
        public void keyPressed(KeyEvent e) {
            if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                btnIniciarSesion.doClick();
            }
        }
    };
}
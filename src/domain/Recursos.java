package domain;

import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import javax.swing.Timer;
import javax.swing.AbstractAction;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.KeyStroke;
import javax.swing.SwingConstants;
import javax.swing.event.AncestorEvent;
import javax.swing.event.AncestorListener;

import gui.Historial;
import gui.RuletaFotos;
import gui.VentanaRutina;
import gui.VentanaEstadisticas;
import gui.VentanaObjetivos;
import gui.VentanaSeguimiento;

public class Recursos {

    public static JPanel crearPanelSur(JFrame ventanaActual, String pantallaActual) {
        JPanel panelSur = new JPanel(new GridLayout(1, 6, 3, 0));
        panelSur.setBackground(Colores.NEGRO_CARBON.getColor());

        JButton btnProgreso = new JButton("Progreso");
        JButton btnRutinas = new JButton("Mis Rutinas");
        JButton btnHistorial = new JButton("Historial");
        JButton btnStats = new JButton("Estadísticas");
        JButton btnObjetivos = new JButton("Objetivos");
        JButton btnruleta = new JButton("Ruleta");

        // Asignar los mismos iconos de VentanaPrincipal ajustados a la barra inferior
        estilizarBotonNavegacion(btnProgreso, "resources/icono_progreso.png", 20, 20);
        estilizarBotonNavegacion(btnRutinas, "resources/icono_rutinas.png", 20, 20);
        estilizarBotonNavegacion(btnHistorial, "resources/icono_historial.png", 20, 20);
        estilizarBotonNavegacion(btnStats, "resources/icono_stats.png", 20, 20);
        estilizarBotonNavegacion(btnObjetivos, "resources/icono_objetivos.png", 20, 20);
        estilizarBotonNavegacion(btnruleta, "resources/icono_ruleta.png", 20, 20);

        // Deshabilitar y atenuar el botón correspondiente a la ventana actual
        switch (pantallaActual) {
            case "Progreso":
                marcarBotonActivo(btnProgreso);
                break;
            case "Mis Rutinas":
                marcarBotonActivo(btnRutinas);
                break;
            case "Historial":
                marcarBotonActivo(btnHistorial);
                break;
            case "Estadísticas":
                marcarBotonActivo(btnStats);
                break;
            case "Objetivos":
                marcarBotonActivo(btnObjetivos);
                break;
            case "Ruleta":
            	marcarBotonActivo(btnruleta);
            	break;
        }

        // Configurar los listeners para navegar y cerrar la ventana actual
        btnProgreso.addActionListener(e -> {
            new VentanaSeguimiento().setVisible(true);
            ventanaActual.dispose();
        });

        btnRutinas.addActionListener(e -> {
            new VentanaRutina().setVisible(true);
            ventanaActual.dispose();
        });

        btnHistorial.addActionListener(e -> {
            new Historial().setVisible(true);
            ventanaActual.dispose();
        });

        btnStats.addActionListener(e -> {
            new VentanaEstadisticas().setVisible(true);
            ventanaActual.dispose();
        });

        btnObjetivos.addActionListener(e -> {
            new VentanaObjetivos().setVisible(true);
            ventanaActual.dispose();
        });
        
        btnruleta.addActionListener(e -> {
        	RuletaFotos ruleta = new RuletaFotos();
            ruleta.setLocation(ventanaActual.getLocation());
            ruleta.setVisible(true);
            ventanaActual.dispose();
        });
        
        

        panelSur.add(btnProgreso);
        panelSur.add(btnRutinas);
        panelSur.add(btnHistorial);
        panelSur.add(btnStats);
        panelSur.add(btnObjetivos);
        panelSur.add(btnruleta);

        return panelSur;
    }

    private static void estilizarBotonNavegacion(JButton boton, String ruta, int ancho, int alto) {
        boton.setFont(new Font("Arial", Font.BOLD, 12));
        boton.setBackground(Colores.DORADO.getColor());
        boton.setForeground(Colores.NEGRO_CARBON.getColor());

        ImageIcon icono = new ImageIcon(ruta);
        Image imagen = icono.getImage().getScaledInstance(ancho, alto, Image.SCALE_SMOOTH);
        boton.setIcon(new ImageIcon(imagen));

        boton.setHorizontalTextPosition(SwingConstants.CENTER);
        boton.setVerticalTextPosition(SwingConstants.BOTTOM);
        boton.setIconTextGap(4);
        boton.setBorder(BorderFactory.createEmptyBorder(6, 4, 6, 4));
        boton.setOpaque(true);
        boton.setContentAreaFilled(true);
        boton.setFocusPainted(false);
    }

    private static void marcarBotonActivo(JButton boton) {
        boton.setEnabled(false);
        boton.setBackground(Colores.GRIS_OSCURO.getColor());
        boton.setForeground(Colores.GRIS_PLATA.getColor());
    }

    public static void configurarAtajoCerrar(JFrame ventana) {
        KeyStroke ctrlW = KeyStroke.getKeyStroke(KeyEvent.VK_W, KeyEvent.CTRL_DOWN_MASK);

        ventana.getRootPane().getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(ctrlW, "cerrarVentana");
        ventana.getRootPane().getActionMap().put("cerrarVentana", new AbstractAction() {
            private static final long serialVersionUID = 1L;

            @Override
            public void actionPerformed(ActionEvent e) {
                ventana.dispose();
            }
        });
    }
    
	 public static JLabel crearReloj() {
	
	     //Crear la etiqueta del reloj
	     JLabel reloj = new JLabel();
	
	     //Establecer el formato de la hora
	     DateTimeFormatter formato =
	         DateTimeFormatter.ofPattern("HH:mm:ss");
	
	     //Configurar el diseño del reloj
	     reloj.setFont(new Font("Arial", Font.BOLD, 20));
	     reloj.setForeground(Colores.DORADO.getColor());
	     reloj.setHorizontalAlignment(SwingConstants.RIGHT);
	
	     //Mostrar la hora actual
	     reloj.setText(LocalTime.now().format(formato));
	
	     //Actualizar la hora cada segundo
	     Timer temporizador = new Timer(1000, e -> {
	         reloj.setText(LocalTime.now().format(formato));
	     });
	
	     //Controlar el temporizador al abrir y cerrar ventanas
	     reloj.addAncestorListener(new AncestorListener() {
	
	         @Override
	         public void ancestorAdded(AncestorEvent e) {
	             reloj.setText(LocalTime.now().format(formato));
	             temporizador.start();
	         }
	
	         @Override
	         public void ancestorRemoved(AncestorEvent e) {
	             temporizador.stop();
	         }
	
	         @Override
	         public void ancestorMoved(AncestorEvent e) {
	         }
	     });
	
	     //Devolver el reloj creado
	     return reloj;
	 }

    
    
    
    
    
    
}
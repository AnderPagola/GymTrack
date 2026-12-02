package gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.Insets;
import java.awt.image.BufferedImage;
import java.time.DayOfWeek;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.DefaultListModel;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.ListSelectionModel;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

import domain.Colores;
import domain.Ejercicio;
import domain.GrupoMuscular;
import domain.PlanRutina;
import domain.Recursos;

public class VentanaRutina extends JFrame {
    private static final long serialVersionUID = 1L;

    // Colores
    private final Color DORADO = Colores.DORADO.getColor();
    private final Color FONDO = Colores.NEGRO_CARBON.getColor();
    private final Color BLANCO = Colores.BLANCO_CALIDO.getColor();

    // Paneles principales
    private JPanel panelPrincipal;
    private JPanel panelRutinas;
    private JPanel panelEjercicios;

    // Lista de ejercicios del dominio
    private DefaultListModel<Ejercicio> modeloEjercicios;
    private JList<Ejercicio> listaEjercicios;

    // Rutinas del dominio
    private PlanRutina rutinaPierna;
    private PlanRutina rutinaTorso;
    private PlanRutina rutinaSeleccionada;
    
    //Hilos y temporizador
    private JLabel lblTiempo = new JLabel("02:30");
    private static Thread hiloDescanso;
    private static int segundos = 150;
    private static VentanaRutina ventanaActual;
    private static boolean iniciado = false;
    
    private JButton iniciar = new JButton("Iniciar");
    private JButton parar = new JButton("Pausar");
    private JButton reiniciar = new JButton("Reiniciar");

    public VentanaRutina() {
        setTitle("GYMTRACK - Gestión de rutinas");
        setSize(600, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        UIManager.put("Button.disabledText", Color.DARK_GRAY);  //Linea hecha con IA(chatGPT)

        // Inicialización de objetos PlanRutina y Ejercicio de domain
        rutinaPierna = new PlanRutina("Pierna y abdomen", "Entrenamiento de tren inferior", GrupoMuscular.PIERNA, DayOfWeek.MONDAY);
        rutinaPierna.agregarEjercicio(new Ejercicio("Prensa inclinada", GrupoMuscular.PIERNA, 4, 12, 120.0));
        rutinaPierna.agregarEjercicio(new Ejercicio("Extensión de cuádriceps", GrupoMuscular.PIERNA, 3, 15, 45.0));
        rutinaPierna.agregarEjercicio(new Ejercicio("Curl de pierna", GrupoMuscular.PIERNA, 3, 12, 40.0));

        rutinaTorso = new PlanRutina("Torso y brazos", "Entrenamiento de tren superior", GrupoMuscular.PECHO, DayOfWeek.WEDNESDAY);
        rutinaTorso.agregarEjercicio(new Ejercicio("Press banca", GrupoMuscular.PECHO, 4, 8, 80.0));
        rutinaTorso.agregarEjercicio(new Ejercicio("Jalón al pecho", GrupoMuscular.ESPALDA, 4, 10, 60.0));
        rutinaTorso.agregarEjercicio(new Ejercicio("Curl de bíceps", GrupoMuscular.BRAZOS, 3, 12, 15.0));

        rutinaSeleccionada = rutinaPierna;

        // Panel principal
        panelPrincipal = new JPanel(new BorderLayout());
        panelPrincipal.setBackground(FONDO);

        crearCabecera();
        crearContenido();

        setContentPane(panelPrincipal);
        add(Recursos.crearPanelSur(this, "Mis Rutinas"), BorderLayout.SOUTH);
        Recursos.configurarAtajoCerrar(this);

        setVisible(true);
    }

    // CABECERA

    private void crearCabecera() {
        JPanel cabecera = new JPanel(new BorderLayout());
        cabecera.setBackground(FONDO);
        cabecera.setBorder(BorderFactory.createEmptyBorder(15, 25, 15, 25));

        // Crear el título
        JLabel titulo = new JLabel("Mis Rutinas");
        titulo.setIcon(cargarIconoDorado("resources/icono_mancuerna.png", 35, 35));
        titulo.setIconTextGap(10);
        titulo.setFont(new Font("Arial", Font.BOLD, 25));
        titulo.setForeground(BLANCO);

        // Crear el reloj digital
        JLabel reloj = Recursos.crearReloj();

        // Añadir el título y el reloj
        cabecera.add(titulo, BorderLayout.WEST);
        cabecera.add(reloj, BorderLayout.EAST);

        panelPrincipal.add(cabecera, BorderLayout.NORTH);
    }

    // CONTENIDO PRINCIPAL
    private void crearContenido() {
        JPanel contenido = new JPanel();
        contenido.setLayout(new BoxLayout(contenido, BoxLayout.Y_AXIS));
        contenido.setBackground(FONDO);
        contenido.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));

        crearPanelRutinas();
        crearPanelEjercicios();

        panelRutinas.setPreferredSize(new Dimension(400, 150));
        panelRutinas.setMaximumSize(new Dimension(Integer.MAX_VALUE, 150));
        panelEjercicios.setPreferredSize(new Dimension(400, 350));

        contenido.add(panelRutinas);
        contenido.add(Box.createVerticalStrut(20));
        contenido.add(panelEjercicios);

        panelPrincipal.add(contenido, BorderLayout.CENTER);
        
        //hilos
        contenido.add(Box.createVerticalStrut(10));
        contenido.add(crearPanelDescanso());
        
        panelPrincipal.add(contenido, BorderLayout.CENTER);
    }

    // PANEL DE RUTINAS
    private void crearPanelRutinas() {
        panelRutinas = new JPanel(new GridLayout(2, 1, 0, 10));
        panelRutinas.setBackground(FONDO);

        JButton pierna = crearBotonRutina(rutinaPierna.getNombre().toUpperCase(), "Seleccionar rutina");
        JButton torso = crearBotonRutina(rutinaTorso.getNombre().toUpperCase(), "Seleccionar rutina");
        pierna.setIcon(cargarIcono("resources/icono_pierna.png", 30, 30));
        torso.setIcon(cargarIcono("resources/icono_torso.png", 30, 30));

        pierna.setIconTextGap(15);
        torso.setIconTextGap(15);

        pierna.addActionListener(e -> {
            rutinaSeleccionada = rutinaPierna;
            actualizarEjercicios();
        });

        torso.addActionListener(e -> {
            rutinaSeleccionada = rutinaTorso;
            actualizarEjercicios();
        });

        panelRutinas.add(pierna);
        panelRutinas.add(torso);
    }

    // ACTUALIZAR LA LISTA
    private void actualizarEjercicios() {
        modeloEjercicios.clear();
        for (Ejercicio ejercicio : rutinaSeleccionada.getEjercicios()) {
            modeloEjercicios.addElement(ejercicio);
        }
    }

    private JButton crearBotonRutina(String titulo, String texto) {
        JButton boton = new JButton(titulo);
        boton.setFont(new Font("Arial", Font.BOLD, 16));
        
        boton.setBackground(DORADO);
        boton.setForeground(BLANCO);
        boton.setOpaque(true);
        boton.setContentAreaFilled(true);
        boton.setFocusPainted(false);
        boton.setBorder(BorderFactory.createLineBorder(DORADO));
        return boton;
    }

    // PANEL DE EJERCICIOS
    private void crearPanelEjercicios() {
        panelEjercicios = new JPanel(new BorderLayout(10, 10));
        panelEjercicios.setBackground(FONDO);
        panelEjercicios.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(DORADO),
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
            )
        );

        JLabel titulo = new JLabel("Ejercicios");
        titulo.setFont(new Font("Arial", Font.BOLD, 20));
        titulo.setForeground(BLANCO);
        titulo.setIcon(cargarIconoDorado("resources/icono_ejercicios.png", 25, 25));
        titulo.setIconTextGap(10);
        panelEjercicios.add(titulo, BorderLayout.NORTH);

        modeloEjercicios = new DefaultListModel<>();
        listaEjercicios = new JList<>(modeloEjercicios);
        listaEjercicios.setFont(new Font("Arial", Font.PLAIN, 16));
        listaEjercicios.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        listaEjercicios.setBackground(FONDO);
        listaEjercicios.setForeground(BLANCO);
        listaEjercicios.setSelectionBackground(DORADO);
        listaEjercicios.setSelectionForeground(FONDO);

        JScrollPane scroll = new JScrollPane(listaEjercicios);
        scroll.setBorder(BorderFactory.createLineBorder(DORADO));
        panelEjercicios.add(scroll, BorderLayout.CENTER);

        JPanel botones = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        botones.setBackground(FONDO);

        JButton anadir = new JButton("Añadir");
        JButton editar = new JButton("Editar");
        JButton eliminar = new JButton("Eliminar");
        
        formatoBoton(anadir);
        formatoBoton(editar);
        formatoBoton(eliminar);
        anadir.setIcon(cargarIcono("resources/icono_anadir.png", 18, 18));
        editar.setIcon(cargarIcono("resources/icono_editar.png", 18, 18));
        eliminar.setIcon(cargarIcono("resources/icono_eliminar.png", 18, 18));
        
        anadir.setPreferredSize(new Dimension(110, 35));
        editar.setPreferredSize(new Dimension(110, 35));
        eliminar.setPreferredSize(new Dimension(110, 35));

        botones.add(anadir);
        botones.add(editar);
        botones.add(eliminar);

        panelEjercicios.add(botones, BorderLayout.SOUTH);

        anadir.addActionListener(e -> anadirEjercicio());
        editar.addActionListener(e -> editarEjercicio());
        eliminar.addActionListener(e -> eliminarEjercicio());

        actualizarEjercicios();
    }

    // AÑADIR EJERCICIO DEL DOMINIO
    private void anadirEjercicio() {
        String nombre = JOptionPane.showInputDialog(this, "Introduce el nombre del ejercicio:");
        if (nombre != null && !nombre.trim().isEmpty()) {
            GrupoMuscular grupo = (GrupoMuscular) JOptionPane.showInputDialog(
                this,
                "Selecciona el grupo muscular:",
                "Grupo Muscular",
                JOptionPane.QUESTION_MESSAGE,
                null,
                GrupoMuscular.values(),
                rutinaSeleccionada.getGrupoPrincipal()
            );

            if (grupo != null) {
                Ejercicio nuevo = new Ejercicio(nombre.trim(), grupo, 3, 10, 20.0);
                rutinaSeleccionada.agregarEjercicio(nuevo);
                actualizarEjercicios();
            }
        }
    }

    // ELIMINAR EJERCICIO DEL DOMINIO
    private void eliminarEjercicio() {
        Ejercicio seleccionado = listaEjercicios.getSelectedValue();
        if (seleccionado == null) {
            JOptionPane.showMessageDialog(this, "Selecciona un ejercicio primero.");
            return;
        }
        rutinaSeleccionada.eliminarEjercicio(seleccionado);
        actualizarEjercicios();
    }

    // EDITAR EJERCICIO DEL DOMINIO
    private void editarEjercicio() {
        Ejercicio seleccionado = listaEjercicios.getSelectedValue();
        if (seleccionado == null) {
            JOptionPane.showMessageDialog(this, "Selecciona un ejercicio primero.");
            return;
        }

        String nombreNuevo = JOptionPane.showInputDialog(this, "Nuevo nombre:", seleccionado.getNombre());
        if (nombreNuevo != null && !nombreNuevo.trim().isEmpty()) {
            seleccionado.setNombre(nombreNuevo.trim());
            actualizarEjercicios();
        }
    }
    
    //=========================================================
    // IMPLEMENTACIÓN DE HILOS
    // Crear panel de descanso
	 private JPanel crearPanelDescanso() {
	     JPanel panel = new JPanel(new FlowLayout());
	     panel.setBackground(FONDO);
	
	     ventanaActual = this;
	
	     lblTiempo.setFont(new Font("Arial", Font.BOLD, 24));
	     lblTiempo.setForeground(DORADO);
	
	     JLabel descanso = (new JLabel("Descanso:"));
	     descanso.setForeground(BLANCO);
	     descanso.setIcon(cargarIconoDorado("resources/icono_temporizador.png", 25, 25));
	     
	     formatoBoton(iniciar);
	     formatoBoton(parar);
	     formatoBoton(reiniciar);
	     iniciar.setIcon(cargarIcono("resources/icono_playbutton.png", 18, 18));
	     parar.setIcon(cargarIcono("resources/icono_pausebutton.png", 18, 18));
	     reiniciar.setIcon(cargarIcono("resources/icono_resetarrow.png", 18, 18));
	     
	     panel.add(descanso);
	     panel.add(lblTiempo);
	     panel.add(iniciar);
	     panel.add(parar);
	     panel.add(reiniciar);
	
	     iniciar.addActionListener(e -> {
	         iniciado = true;
	         iniciarDescanso();
	         actualizarTiempo();
	     });
	
	     parar.addActionListener(e -> {
	         if (hiloDescanso != null) {
	             pararDescanso();
	         } else {
	             iniciarDescanso();
	         }
	
	         actualizarTiempo();
	     });
	
	     reiniciar.addActionListener(e -> {
	         pararDescanso();
	         segundos = 150;
	         iniciado = false;
	         actualizarTiempo();
	     });
	
	     actualizarTiempo();
	
	     return panel;
	 }
	 
	//Funcion para no repetir el mismo codigo de colores y
	//estilo en todos los botones
	 private void formatoBoton(JButton boton) {
		    boton.setFont(new Font("Arial", Font.BOLD, 14));
		    boton.setBackground(DORADO);
		    boton.setForeground(BLANCO);
		    boton.setOpaque(true);
		    boton.setContentAreaFilled(true);
		    boton.setFocusPainted(false);
		    boton.setMargin(new Insets(5, 10, 5, 10));
		    boton.setIconTextGap(5);
		}
	
	// Parte de función corregida con IA(chatGPT)
	// Iniciar descanso
	private void iniciarDescanso() {
	
	  if (hiloDescanso != null) {
	      return;
	  }
	
	  if (segundos == 0) {
	      segundos = 60;
	      actualizarTiempo();
	  }
	
	  hiloDescanso = new Thread(() -> {
	
	      Thread actual = Thread.currentThread();
	
	      while (!actual.isInterrupted()) {
	
	          try {
	              Thread.sleep(1000);
	          } catch (InterruptedException e) {
	              return;
	          }
	
	          SwingUtilities.invokeLater(() -> {
	
	              if (hiloDescanso == actual) {
	
	                  segundos--;
	
	                  if (segundos == 0){
	                	  pararDescanso();
	                      iniciado = false;
	                  }
	
	                  if (ventanaActual != null) {
	                      ventanaActual.actualizarTiempo();
	                  }
	              }
	          });
	      }
	  });
	
	  hiloDescanso.setDaemon(true);
	  hiloDescanso.start();
	}
	
	// Pausar el temporizador
	private static void pararDescanso() {
	    if (hiloDescanso != null) {
	        hiloDescanso.interrupt();
	        hiloDescanso = null;
	    }
	}
	// Función hecha con IA(chatGPT)
	// Actualizar los minutos y segundos del JLabel
	private void actualizarTiempo() {
	    lblTiempo.setText(String.format("%02d:%02d",
	            segundos / 60, segundos % 60));

	    iniciar.setEnabled(!iniciado);
	    parar.setEnabled(iniciado);

	    if (hiloDescanso != null) {
	        parar.setText("Pausar");
	        parar.setIcon(cargarIcono("resources/icono_pausebutton.png", 18, 18));
	    } else {
	        parar.setText("Continuar");
	        parar.setIcon(cargarIcono("resources/icono_playbutton.png", 18, 18));
	    }

	    if (!iniciado) {
	        parar.setText("Pausar");
	        parar.setIcon(cargarIcono("resources/icono_pausebutton.png", 18, 18));
	    }
	}
	
	// Cerrar la ventana sin detener el temporizador
	@Override
	public void dispose() {
	    if (ventanaActual == this) {
	        ventanaActual = null;
	    }
	
	    super.dispose();
	  }
	

private ImageIcon cargarIcono(String ruta, int ancho, int alto) {
    ImageIcon icono = new ImageIcon(ruta);
    Image imagen = icono.getImage().getScaledInstance(
            ancho, alto, Image.SCALE_SMOOTH);

    return new ImageIcon(imagen);
	}

//Funcion hecha con IA(chatGPT)
private ImageIcon cargarIconoDorado(String ruta, int ancho, int alto) {
    ImageIcon icono = cargarIcono(ruta, ancho, alto);
    BufferedImage imagen = new BufferedImage(ancho, alto,
            BufferedImage.TYPE_INT_ARGB);

    java.awt.Graphics2D g = imagen.createGraphics();
    g.drawImage(icono.getImage(), 0, 0, null);
    g.setComposite(java.awt.AlphaComposite.SrcIn);
    g.setColor(DORADO);
    g.fillRect(0, 0, ancho, alto);
    g.dispose();

    return new ImageIcon(imagen);
  }

}
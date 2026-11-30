package gui;

import java.awt.Image;
import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.AtomicMoveNotSupportedException;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;
import javax.swing.ImageIcon;

import domain.Colores;
import domain.Recursos;
import domain.RegistroPeso;

public class VentanaSeguimiento extends JFrame {
    private static final long serialVersionUID = 1L;
    
 // Lista compartida de mediciones corporales
    private static final ArrayList<RegistroPeso> registrosPeso = new ArrayList<>();
    private static final Path ARCHIVO_PESO = Path.of(System.getProperty("user.home"), "GymTrack", "mediciones.csv");
    private static boolean datosCargados = false;

    private JTextField txtPesoCorporal;
    private JTextField txtPorcentajeGrasa;
    private DefaultTableModel modeloPeso;
    private JTable tablaPeso;

    public VentanaSeguimiento() {
        setTitle("GymTrack - Seguimiento del progreso");
        setSize(600, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        
        if (!datosCargados) {
            cargarRegistrosPeso();
        }

       

        // Panel principal
        JPanel panelPrincipal = new JPanel(new BorderLayout(10, 10));
        panelPrincipal.setBackground(Colores.NEGRO_CARBON.getColor());

        // Título
        JLabel titulo = new JLabel("Seguimiento del progreso", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 26));
        titulo.setBorder(BorderFactory.createEmptyBorder(20, 10, 10, 10));

        //Crear un panel superior
        JPanel panelSuperior = new JPanel(new BorderLayout());
        panelSuperior.setBackground(Colores.NEGRO_CARBON.getColor());
        
        //Crear el reloj digital
        JLabel reloj = Recursos.crearReloj();
        reloj.setBorder(BorderFactory.createEmptyBorder(10,10,0,20));
        
        //Añadir el reloj y el título al panel superior
        panelSuperior.add(reloj, BorderLayout.NORTH);
        panelSuperior.add(titulo, BorderLayout.CENTER);
        
        panelPrincipal.add(panelSuperior, BorderLayout.NORTH);
        
        
        // Panel central dividido en accesos (izquierda) y registro corporal (derecha)
        JPanel panelCentro = new JPanel(new GridLayout(1, 2, 20, 10));
        panelCentro.setBackground(Colores.NEGRO_CARBON.getColor());
        panelCentro.setBorder(BorderFactory.createEmptyBorder(15, 30, 20, 30));

        //Panel izquierdo: Botones de entrenamiento
        JPanel panelBotones = new JPanel(new GridLayout(3, 1, 15, 15));
        panelBotones.setBackground(Colores.NEGRO_CARBON.getColor());
        panelBotones.setBorder(BorderFactory.createTitledBorder("Entrenamientos"));

        JButton botonRegistrar = new JButton("Registrar Entrenamiento");
        botonRegistrar.addActionListener(e -> {
            VentanaRegistro ventana = new VentanaRegistro();
            ventana.setVisible(true);
        });

        JButton botonHistorial = new JButton("Consultar Historial");
        botonHistorial.addActionListener(e -> {
            VentanaHistorial ventana = new VentanaHistorial();
            ventana.setVisible(true);
        });

        JButton botonProgreso = new JButton("Consultar Progreso");
        botonProgreso.addActionListener(e -> {
            VentanaProgreso ventana = new VentanaProgreso();
            ventana.setVisible(true);
        });

        // Añadir los iconos a los botones
        configurarIcono(botonRegistrar, "resources/icono_registrar.png");
        configurarIcono(botonHistorial, "resources/icono_historial.png");
        configurarIcono(botonProgreso, "resources/icono_progreso.png");

        // Añadir los botones al panel
        panelBotones.add(botonRegistrar);
        panelBotones.add(botonHistorial);
        panelBotones.add(botonProgreso);

        //Panel derecho: Registro corporal conectado a domain.RegistroPeso
        JPanel panelCorporal = new JPanel(new BorderLayout(10, 10));
        panelCorporal.setBackground(Colores.GRIS_OSCURO.getColor());
        panelCorporal.setBorder(BorderFactory.createTitledBorder("Control de Peso Corporal"));

        JPanel formPeso = new JPanel(new GridLayout(3, 2, 8, 8));
        formPeso.setBackground(Colores.GRIS_OSCURO.getColor());
        formPeso.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        formPeso.add(new JLabel("Peso corporal (kg):"));
        txtPesoCorporal = new JTextField();
        formPeso.add(txtPesoCorporal);

        formPeso.add(new JLabel("Porcentaje grasa (%):"));
        txtPorcentajeGrasa = new JTextField();
        formPeso.add(txtPorcentajeGrasa);

        JButton btnGuardarPeso = new JButton("Añadir Medición");
        btnGuardarPeso.addActionListener(e -> agregarRegistroPeso());
        formPeso.add(new JLabel());
        formPeso.add(btnGuardarPeso);

        String[] columnasPeso = {"Fecha", "Peso (kg)", "% Grasa"};
        modeloPeso = new DefaultTableModel(columnasPeso, 0) {
            private static final long serialVersionUID = 1L;

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tablaPeso = new JTable(modeloPeso);
        tablaPeso.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scrollPeso = new JScrollPane(tablaPeso);

        panelCorporal.add(formPeso, BorderLayout.NORTH);
        panelCorporal.add(scrollPeso, BorderLayout.CENTER);
        
        JButton botonEliminarPeso = new JButton("Eliminar Medición");
        botonEliminarPeso.addActionListener(e -> eliminarRegistroPeso());
        panelCorporal.add(botonEliminarPeso, BorderLayout.SOUTH);
        
        actualizarTablaPeso();

        panelCentro.add(panelBotones);
        panelCentro.add(panelCorporal);

        panelPrincipal.add(panelCentro, BorderLayout.CENTER);
        add(panelPrincipal, BorderLayout.CENTER);

        // Barra inferior y atajo Ctrl + W desde domain.Recursos
        add(Recursos.crearPanelSur(this, "Progreso"), BorderLayout.SOUTH);
        EstiloProgreso.aplicar(getContentPane());
        titulo.setForeground(Colores.DORADO.getColor());
        
        reloj.setForeground(Colores.DORADO.getColor());
        
        Recursos.configurarAtajoCerrar(this);

        setVisible(true);
    }
    
    private void configurarIcono(JButton boton, String ruta) {
    	//Cargar la imagen
    	ImageIcon icono = new ImageIcon(ruta);
    	
    	//Ajustar el tamaño
    	Image imagen = icono.getImage().getScaledInstance(40, 40, Image.SCALE_SMOOTH);
    	
    	//Añadir el icono al boton
    	boton.setIcon(new ImageIcon(imagen));
    	
    	//Colocar el texto debajo del icono
    	boton.setHorizontalTextPosition(SwingConstants.CENTER);
    	boton.setVerticalTextPosition(SwingConstants.BOTTOM);
    	
    	//Separacion entre el icono y el texto
    	boton.setIconTextGap(8); 
    	boton.setFocusPainted(false);
    
    }


	private void eliminarRegistroPeso() {
	
	    if (!datosCargados) {
	        JOptionPane.showMessageDialog(this, "No se han cargado correctamente las mediciones.");
	        return;
	    }
	
	    // Obtener la fila seleccionada
	    int filaSeleccionada = tablaPeso.getSelectedRow();
	
	    // Comprobar si hay una fila seleccionada
	    if (filaSeleccionada == -1) {
	
	        JOptionPane.showMessageDialog(this, "Debes seleccionar una medición para eliminarla.");
	        
	        return;
	    }
	
	    // Solicitar confirmación
	    int confirmacion = JOptionPane.showConfirmDialog(
	        this,
	        "¿Estás seguro de que quieres eliminar esta medición?",
	        "Eliminar medición",
	        JOptionPane.YES_NO_OPTION,
	        JOptionPane.WARNING_MESSAGE
	    );
	
	    // Comprobar la confirmación
	    if (confirmacion == JOptionPane.YES_OPTION) {
	    	
	        int indice = tablaPeso.convertRowIndexToModel(filaSeleccionada);
	
	        // Eliminar la medición de la lista
	        RegistroPeso eliminado = registrosPeso.remove(indice);
	
	        try {
	            guardarRegistrosPeso();
	            
	        } catch (IOException ex) {
	            // Recuperar la medición si falla el guardado
	            registrosPeso.add(indice, eliminado);
	
	            JOptionPane.showMessageDialog(this,
	                "No se ha podido eliminar la medición.");
	            return;
	        }
	        // Actualizar la tabla
	        actualizarTablaPeso();
	
	        JOptionPane.showMessageDialog(this,
	            "Medición eliminada correctamente.");
	    }
	}



    private void agregarRegistroPeso() {

    	if (!datosCargados) {
    		JOptionPane.showMessageDialog(this,
    				"No se pueden guardar mediciones porque los datos no se han cargado correctamente.");
    		return;
    	}

    	try {
    		double peso = Double.parseDouble(txtPesoCorporal.getText().trim());
    		double grasa = Double.parseDouble(txtPorcentajeGrasa.getText().trim());

    		//Validar los datos introducidos
    		if (!Double.isFinite(peso) || !Double.isFinite(grasa) || peso <= 0 || grasa < 0 || grasa > 100) {
    			JOptionPane.showMessageDialog(this, "Introduce valores válidos para peso y grasa.");
    			return;
    		}
    		// Crear la nueva medición
    		RegistroPeso nuevo = new RegistroPeso(LocalDate.now(), peso, grasa);
    		registrosPeso.add(nuevo);

    		try {
    			guardarRegistrosPeso();	
    		}
    		catch (IOException ex) {

    			// Deshacer la incorporación si no se ha podido guardar
    			registrosPeso.remove(registrosPeso.size() - 1);
    			JOptionPane.showMessageDialog(this, "No se ha podido guardar la medición.");
    			return;
    		}
	        //Limpiar los campos
	        txtPesoCorporal.setText("");
	        txtPorcentajeGrasa.setText("");
	
	        //Actualizar la tabla
	        actualizarTablaPeso();
	        
	    } catch (NumberFormatException ex) {
	
	        JOptionPane.showMessageDialog(this, "El peso y el porcentaje de grasa deben ser numéricos.");
	    }
	}

    private void actualizarTablaPeso() {
        modeloPeso.setRowCount(0);
        for (RegistroPeso rp : registrosPeso) {
            modeloPeso.addRow(new Object[]{
                rp.getFecha(),
                rp.getPesoCorporal(),
                rp.getPorcentajeGrasa()
            });
        }
    }
    
	 private void guardarRegistrosPeso() throws IOException {
	
	     //Crear la carpeta GymTrack si no existe
	     Files.createDirectories(ARCHIVO_PESO.getParent());
	
	     //Crear una lista con las líneas del archivo
	     ArrayList<String> lineas = new ArrayList<>();
	
	     //Recorrer todas las mediciones registradas
	     for (RegistroPeso rp : registrosPeso) {
	    	 
	         String linea = rp.getFecha() + ";"
	             + rp.getPesoCorporal() + ";"
	             + rp.getPorcentajeGrasa();
	         lineas.add(linea);
	     }
	
	     //Crear un archivo temporal
	     Path temporal = Files.createTempFile(
	         ARCHIVO_PESO.getParent(), "mediciones-", ".tmp"
	     );
	     try {
	         //Escribir todas las mediciones
	         Files.write(temporal, lineas);
	
	         //Sustituir el archivo anterior por el actualizado
	         try {
	             Files.move(
	                 temporal,
	                 ARCHIVO_PESO,
	                 StandardCopyOption.REPLACE_EXISTING,
	                 StandardCopyOption.ATOMIC_MOVE
	             );
	         } catch (AtomicMoveNotSupportedException ex) {
	             Files.move(
	                 temporal,
	                 ARCHIVO_PESO,
	                 StandardCopyOption.REPLACE_EXISTING
	             );
	         }
	     } finally {
	         //Eliminar el archivo temporal si sigue existiendo
	         Files.deleteIfExists(temporal);
	     }
	 }
 

	private void cargarRegistrosPeso() {
	
	  try {
	      //Comprobar si existe el archivo
	      if (Files.notExists(ARCHIVO_PESO)) {
	          datosCargados = true;
	          return;
	      }
	
	      //Crear una lista temporal
	      ArrayList<RegistroPeso> registrosCargados = new ArrayList<>();
	
	      //Leer todas las líneas del archivo
	      for (String linea : Files.readAllLines(ARCHIVO_PESO)) {
	
	          // Ignora líneas vacías
	          if (linea.isBlank()) {
	        	  continue;
	          }
	
	          //Separar los datos
	          String[] datos = linea.split(";", -1);
	
	          if (datos.length != 3) {
	              throw new IOException("Formato de medición incorrecto.");
	          }
	
	          //Convertir los datos a sus tipos correspondientes
	          LocalDate fecha = LocalDate.parse(datos[0]);
	
	          double peso = Double.parseDouble(datos[1]);
	
	          double grasa = Double.parseDouble(datos[2]);
	
	          //Crear el objeto RegistroPeso
	          RegistroPeso registro = new RegistroPeso(fecha, peso, grasa);
	          registrosCargados.add(registro);
	      }
	      
	      //Actualizar la lista únicamente si la lectura ha sido correcta
	      registrosPeso.clear();      
	      registrosPeso.addAll(registrosCargados);
	      datosCargados = true;
	      
	  	} catch (IOException | RuntimeException ex) {
	      datosCargados = false;
	      JOptionPane.showMessageDialog(this, "No se han podido cargar las mediciones.\n" + ex.getMessage(),
	    	"Error de lectura", JOptionPane.ERROR_MESSAGE);
	  	}
	}


    public static List<RegistroPeso> getRegistrosPeso() {
        return new ArrayList<>(registrosPeso);
    }
}
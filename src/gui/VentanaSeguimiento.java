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
import java.sql.SQLException;

import db.GestorBD;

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
    
    private final List<RegistroPeso> medicionesTabla = new ArrayList<>();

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
            JOptionPane.showMessageDialog(this,
                "No se han cargado correctamente las mediciones.");
            return;
        }

        // Obtener la fila seleccionada
        int filaSeleccionada = tablaPeso.getSelectedRow();

        if (filaSeleccionada == -1) {
            JOptionPane.showMessageDialog(this,
                "Debes seleccionar una medición para eliminarla.");
            return;
        }

        // Obtener la medición seleccionada
        int indice = tablaPeso.convertRowIndexToModel(filaSeleccionada);

        RegistroPeso eliminado = medicionesTabla.get(indice);

        // Solicitar confirmación
        int confirmacion = JOptionPane.showConfirmDialog(
            this,
            "¿Estás seguro de que quieres eliminar esta medición?",
            "Eliminar medición",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE
        );

        if (confirmacion != JOptionPane.YES_OPTION) {
            return;
        }

        try {

            // Eliminar la medición de la base de datos
            GestorBD.eliminarRegistroPeso(eliminado.getId());

            // Eliminar la medición de la lista
            registrosPeso.removeIf(
                rp -> rp.getId() == eliminado.getId()
            );

            // Actualizar la tabla
            actualizarTablaPeso();

            JOptionPane.showMessageDialog(this,
                "Medición eliminada correctamente.");

        } catch (SQLException ex) {

            JOptionPane.showMessageDialog(this,
                "No se ha podido eliminar la medición.\n"
                + ex.getMessage(),
                "Error de eliminación",
                JOptionPane.ERROR_MESSAGE);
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

            // Validar los datos introducidos
            if (!Double.isFinite(peso) || !Double.isFinite(grasa)
                    || peso <= 0 || grasa < 0 || grasa > 100) {

                JOptionPane.showMessageDialog(this,
                    "Introduce valores válidos para peso y grasa.");
                return;
            }

            // Crear la nueva medición
            RegistroPeso nuevo = new RegistroPeso(LocalDate.now(), peso, grasa);

            // Guardar la medición en la base de datos
            GestorBD.insertarRegistroPeso(nuevo);

            // Añadir la medición a la lista
            registrosPeso.add(nuevo);

            // Limpiar los campos
            txtPesoCorporal.setText("");
            txtPorcentajeGrasa.setText("");

            // Actualizar la tabla
            actualizarTablaPeso();

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(this,
                "El peso y el porcentaje de grasa deben ser numéricos.");

        } catch (SQLException ex) {

            JOptionPane.showMessageDialog(this,
                "No se ha podido guardar la medición.\n" + ex.getMessage(),
                "Error de guardado",
                JOptionPane.ERROR_MESSAGE);
        }
    }

     private void actualizarTablaPeso() {

        // Limpiar la tabla y sus referencias
        modeloPeso.setRowCount(0);
        medicionesTabla.clear();

        // Recorrer las mediciones registradas
        for (RegistroPeso rp : registrosPeso) {

            modeloPeso.addRow(new Object[]{
                rp.getFecha(),
                rp.getPesoCorporal(),
                rp.getPorcentajeGrasa()
            });

            medicionesTabla.add(rp);
        }
    }
    
 

     private void cargarRegistrosPeso() {

    	    try {

    	        // Importar las mediciones antiguas del CSV
    	        migrarCSV();

    	        // Recuperar las mediciones de la base de datos
    	        List<RegistroPeso> registrosCargados =
    	                GestorBD.cargarRegistrosPeso();

    	        // Actualizar la lista de mediciones
    	        registrosPeso.clear();
    	        registrosPeso.addAll(registrosCargados);

    	        datosCargados = true;

    	    } catch (SQLException | IOException | RuntimeException ex) {

    	        datosCargados = false;

    	        JOptionPane.showMessageDialog(this,
    	            "No se han podido cargar las mediciones.\n" + ex.getMessage(),
    	            "Error de carga",
    	            JOptionPane.ERROR_MESSAGE);
    	    }
    	}
     
     private void migrarCSV() throws IOException, SQLException {

         // Comprobar si existe el archivo antiguo
         if (Files.notExists(ARCHIVO_PESO)) {
             return;
         }

         List<RegistroPeso> datosCSV = new ArrayList<>();

         // Leer todas las mediciones antiguas
         for (String linea : Files.readAllLines(ARCHIVO_PESO)) {

             // Ignorar las líneas vacías
             if (linea.isBlank()) {
                 continue;
             }

             // Separar los datos de cada medición
             String[] datos = linea.split(";", -1);

             if (datos.length != 3) {
                 throw new IOException("Formato de medición incorrecto.");
             }

             // Convertir los datos
             LocalDate fecha = LocalDate.parse(datos[0]);
             double peso = Double.parseDouble(datos[1]);
             double grasa = Double.parseDouble(datos[2]);

             // Validar las mediciones antiguas
             if (!Double.isFinite(peso) || !Double.isFinite(grasa)
                     || peso <= 0 || grasa < 0 || grasa > 100) {

                 throw new IOException("Existe una medición incorrecta en el CSV.");
             }

             // Añadir la medición a la lista temporal
             datosCSV.add(new RegistroPeso(fecha, peso, grasa));
         }

         // Importar las mediciones a SQLite una sola vez
         GestorBD.migrarRegistrosPeso(datosCSV);
     }


    public static List<RegistroPeso> getRegistrosPeso() {
        return new ArrayList<>(registrosPeso);
    }
}
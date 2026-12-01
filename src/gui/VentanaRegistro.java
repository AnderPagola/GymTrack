package gui;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.Label;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.sql.SQLException;

import db.GestorBD;


import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

import domain.Colores;
import domain.Ejercicio;
import domain.Entrenamiento;
import domain.GrupoMuscular;
import domain.Recursos;

public class VentanaRegistro extends JFrame {
    private static final long serialVersionUID = 1L;

    private JTextField campoEjercicio;
    private JComboBox<GrupoMuscular> comboGrupo;
    private JTextField campoPeso;
    private JTextField campoSeries;
    private JTextField campoRepes;
    private JTextField campoFecha;

    // Lista que almacena los entrenamientos usando el modelo de domain
    private static List<Entrenamiento> entrenamientos = new ArrayList<>();

    // Controlar si los datos se han cargado correctamente
    private static boolean datosCargados = false;    

    public VentanaRegistro() {
        setTitle("GymTrack - Registrar entrenamiento");
        setSize(500, 470);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panelPrincipal = new JPanel(new BorderLayout(10, 10));
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        //Crear el titulo de la ventana
        JLabel titulo = new JLabel("Registrar entrenamiento", SwingConstants.CENTER);
        titulo.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 22));
        
        //Crear el panel superior
        JPanel panelSuperior = new JPanel(new BorderLayout());
        panelSuperior.setBackground(Colores.NEGRO_CARBON.getColor());
        
        //Crear el reloj
        JLabel reloj = Recursos.crearReloj();
        reloj.setBorder(BorderFactory.createEmptyBorder(0,0,10,0));
        
        panelSuperior.add(reloj, BorderLayout.NORTH);
        panelSuperior.add(titulo, BorderLayout.CENTER);
        panelPrincipal.add(panelSuperior, BorderLayout.NORTH);
        
        

        JPanel panelFormulario = new JPanel(new GridLayout(6, 2, 10, 15));

        panelFormulario.add(new Label("Ejercicio: "));
        campoEjercicio = new JTextField();
        panelFormulario.add(campoEjercicio);

        panelFormulario.add(new JLabel("Grupo Muscular: "));
        comboGrupo = new JComboBox<>(GrupoMuscular.values());
        panelFormulario.add(comboGrupo);

        panelFormulario.add(new JLabel("Peso (kg): "));
        campoPeso = new JTextField();
        panelFormulario.add(campoPeso);

        panelFormulario.add(new JLabel("Series: "));
        campoSeries = new JTextField();
        panelFormulario.add(campoSeries);

        panelFormulario.add(new JLabel("Repeticiones: "));
        campoRepes = new JTextField();
        panelFormulario.add(campoRepes);

        panelFormulario.add(new JLabel("Fecha (AAAA-MM-DD): "));
        campoFecha = new JTextField(LocalDate.now().toString());
        panelFormulario.add(campoFecha);

        panelPrincipal.add(panelFormulario, BorderLayout.CENTER);

        JPanel panelBotones = new JPanel(new FlowLayout());
        JButton botonGuardar = new JButton("Guardar entrenamiento");
        JButton botonCancelar = new JButton("Cancelar");

        panelBotones.add(botonGuardar);
        panelBotones.add(botonCancelar);
        panelPrincipal.add(panelBotones, BorderLayout.SOUTH);

        botonCancelar.addActionListener(e -> dispose());
        botonGuardar.addActionListener(e -> guardarEntrenamiento());

        add(panelPrincipal);
        EstiloProgreso.aplicar(getContentPane());
        titulo.setForeground(Colores.DORADO.getColor());
        reloj.setForeground(Colores.DORADO.getColor());
        
        Recursos.configurarAtajoCerrar(this);
    }

    private void guardarEntrenamiento() {

        // Cargar los entrenamientos anteriores antes de guardar
        if (!cargarEntrenamientos()) {
            return;
        }

        try {
            String nombreEjercicio = campoEjercicio.getText().trim();
            GrupoMuscular grupo = (GrupoMuscular) comboGrupo.getSelectedItem();
            double peso = Double.parseDouble(campoPeso.getText());
            int series = Integer.parseInt(campoSeries.getText());
            int repeticiones = Integer.parseInt(campoRepes.getText());
            LocalDate fecha = LocalDate.parse(campoFecha.getText());

            if (nombreEjercicio.isEmpty() || grupo == null
                || !Double.isFinite(peso) || peso < 0 || series <= 0 || repeticiones <= 0) {
            	JOptionPane.showMessageDialog(this, "Comprueba que todos los campos sean correctos.");
                return;
            }

            // Crear entidades de domain
            Ejercicio nuevoEjercicio = new Ejercicio(nombreEjercicio, grupo, series, repeticiones, peso);
            nuevoEjercicio.setCompletado(true);

            Entrenamiento nuevoEntrenamiento = new Entrenamiento(fecha, nombreEjercicio, grupo, 60, true);
            nuevoEntrenamiento.agregarEjercicio(nuevoEjercicio);

            // Añadir el nuevo entrenamiento a la lista
            entrenamientos.add(nuevoEntrenamiento);

            try {

                // Guardar los entrenamientos en la base de datos
                GestorBD.guardarEntrenamientos(entrenamientos);

            } catch (SQLException | RuntimeException e) {

                // Deshacer la incorporación si falla el guardado
                entrenamientos.remove(entrenamientos.size() - 1);

                // Obligar a recuperar los datos antes del siguiente intento
                datosCargados = false;

                // Informar del error
                JOptionPane.showMessageDialog(
                    this,
                    "No se ha podido guardar el entrenamiento.\n"
                        + e.getMessage(),
                    "Error de guardado",
                    JOptionPane.ERROR_MESSAGE
                );

                return;
            }

            // Confirmar que el entrenamiento se ha guardado correctamente
            JOptionPane.showMessageDialog(this, "Entrenamiento registrado correctamente");
            
            campoEjercicio.setText("");
            campoPeso.setText("");
            campoSeries.setText("");
            campoRepes.setText("");
            campoFecha.setText(LocalDate.now().toString());

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "El peso, las series y las repeticiones deben ser números.");
        } catch (java.time.format.DateTimeParseException e) {
            JOptionPane.showMessageDialog(this, "La fecha debe tener el formato AAAA-MM-DD y no pasarse de sus límites.");
        }
    }
    
    private static boolean cargarEntrenamientos() {
    	//Evitar cargar los datos varias veces
    	if(datosCargados) {
    		return true;
    	}
    	try {
    		//Recuperar los entrenamientos de SQLite
    		entrenamientos = GestorBD.cargarEntrenamientos();
    		
    		// Indicar que los entrenamientos se han cargado correctamente
    		datosCargados = true;
    		
    		return true;
    	} catch(SQLException | RuntimeException e) {
    		datosCargados = false;
    		JOptionPane.showMessageDialog(null, "No se han podido cargar los entrenamientos.\n" 
    				+ e.getMessage(), "Error de carga", JOptionPane.ERROR_MESSAGE);
    		return false;
    	}
    	
    	
    }
    
    public static boolean eliminarEjercicio(Entrenamiento entrenamiento, Ejercicio ejercicio) {
    	
    	//Comprobamos que los datos se han cargado
    	if(!cargarEntrenamientos()) {
    		return false;
    	}
    	
    	//Buscamos la posicion del entrenamiento
    	int indiceEntrenamiento = entrenamientos.indexOf(entrenamiento);
    	
    	//Buscamos la posicion del ejercicio
    	int indiceEjercicio = entrenamiento.getEjerciciosRealizados().indexOf(ejercicio);
    	
    	//Comprobamos que ambos existen
    	if(indiceEntrenamiento == -1 || indiceEjercicio == -1) {
    		JOptionPane.showMessageDialog(null, "El ejercicio seleccionado ya no esta disponible.");
    		return false;
    	}
    	
    	//Eliminamos el ejercicio seleccionado
    	entrenamiento.getEjerciciosRealizados().remove(indiceEjercicio);
    	
    	//Coomprobar si el entrenamiento se ha quedado vacio
    	boolean entrenamientoVacio = entrenamiento.getEjerciciosRealizados().isEmpty();
    	
    	//En caso de no quedar ejercicios, eliminamos tambien el entrenamiento
    	if(entrenamientoVacio) {
    		entrenamientos.remove(indiceEntrenamiento);
    	}
    	
    	try {
    		//Guardamos los cambios
    		GestorBD.guardarEntrenamientos(entrenamientos);
    		return true;
    	}catch(SQLException | RuntimeException e) {
    		
    		//Recuperamos el entrenamiento si se habia eliminado
    		if(entrenamientoVacio) {
    			entrenamientos.add(indiceEntrenamiento, entrenamiento);
    		}
    		
    		//Recuperar el ejercicio eliminado
    		entrenamiento.getEjerciciosRealizados().add(indiceEjercicio, ejercicio);
    		datosCargados = false;
    		
    		JOptionPane.showMessageDialog(null, "No se ha podido eliminar el ejercicio.\n"
    				+ e.getMessage(), "Error de eliminacion", JOptionPane.ERROR_MESSAGE);
    		return false;
    		
    	}
    	
    	
    	
    }
    

    public static List<Entrenamiento> obtenerEntrenamientos() {

        // Recuperar los datos guardados si todavía no se han cargado
        cargarEntrenamientos();

        // Devolver una copia de la lista de entrenamientos
        return new ArrayList<>(entrenamientos);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            VentanaRegistro ventana = new VentanaRegistro();
            ventana.setVisible(true);
        });
    }
}
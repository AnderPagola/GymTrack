package gui;

import java.awt.BorderLayout;
import java.util.List;

import java.awt.FlowLayout;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.ListSelectionModel;
import java.util.ArrayList;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;
import javax.swing.BorderFactory;

import domain.Colores;
import domain.Ejercicio;
import domain.Entrenamiento;
import domain.Recursos;

public class VentanaHistorial extends JFrame {
    private static final long serialVersionUID = 1L;

    private JTable tablaEntrenamientos;
    private DefaultTableModel modeloTabla;
    // Relacionar cada fila con su entrenamiento y ejercicio
    private final List<Entrenamiento> entrenamientosTabla = new ArrayList<>();
    private final List<Ejercicio> ejerciciosTabla = new ArrayList<>();

    public VentanaHistorial() {
        setTitle("GymTrack - Historial de entrenamientos");
        setSize(800, 450);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panelPrincipal = new JPanel(new BorderLayout(10, 10));

     // Crear el título de la ventana
        JLabel titulo = new JLabel("Historial de entrenamientos", SwingConstants.CENTER);
        titulo.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 22));

        // Crear el panel superior
        JPanel panelSuperior = new JPanel(new BorderLayout());
        panelSuperior.setBackground(Colores.NEGRO_CARBON.getColor());

        // Crear el reloj digital
        JLabel reloj = Recursos.crearReloj();
        reloj.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 20));

        panelSuperior.add(reloj, BorderLayout.NORTH);
        panelSuperior.add(titulo, BorderLayout.CENTER);
        panelPrincipal.add(panelSuperior, BorderLayout.NORTH);

        String[] columnas = {"Ejercicio", "Grupo Muscular", "Peso (kg)", "Series", "Repeticiones", "Fecha"};

        modeloTabla = new DefaultTableModel(columnas, 0) {
            private static final long serialVersionUID = 1L;

            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };

        tablaEntrenamientos = new JTable(modeloTabla);
        // Permitir seleccionar únicamente una fila
        tablaEntrenamientos.setSelectionMode(
            ListSelectionModel.SINGLE_SELECTION
        );
        JScrollPane desplazamiento = new JScrollPane(tablaEntrenamientos);
        
        panelPrincipal.add(desplazamiento, BorderLayout.CENTER);

	     // Crear el panel inferior para el botón
	     JPanel panelBotones = new JPanel(new FlowLayout());
	     panelBotones.setBackground(Colores.NEGRO_CARBON.getColor());
	
	     // Crear el botón para eliminar el ejercicio seleccionado
	     JButton botonEliminar = new JButton("Eliminar ejercicio");

	     // Ejecutar el método de eliminación al pulsar el botón
	     botonEliminar.addActionListener(e -> eliminarEjercicio());	
	     // Añadir el botón al panel inferior
	     panelBotones.add(botonEliminar);
	
	     // Añadir el panel a la ventana
	     panelPrincipal.add(panelBotones, BorderLayout.SOUTH);
	
	     // Cargar los entrenamientos registrados
	     cargarEntrenamientos();
        

        add(panelPrincipal);
        EstiloProgreso.aplicar(getContentPane());
        titulo.setForeground(Colores.DORADO.getColor());
        reloj.setForeground(Colores.DORADO.getColor());
        Recursos.configurarAtajoCerrar(this);
    }

    private void eliminarEjercicio() {
		// TODO Auto-generated method stub
    	
    	//Obtener la fila seleccionada
    	int fila = tablaEntrenamientos.getSelectedRow();
    	
    	//Comprobamos si se ha seleccionado algun ejercicio
    	if(fila == -1) {
    		JOptionPane.showMessageDialog(this, 
    				"Selecciona el ejercicio que deseas eliminar");
    		return;
    	}
    	
    	//Obtener el índice real de la fila
    	fila = tablaEntrenamientos.convertRowIndexToModel(fila);
    	
    	//recuperamos el entrenamiento y ejercicio seleccionados
    	Entrenamiento entrenamiento = entrenamientosTabla.get(fila);
    	Ejercicio ejercicio = ejerciciosTabla.get(fila);
    	
    	//Solicitar confirmacion antes de eliminar
    	int confirmacion = JOptionPane.showConfirmDialog(this, 
    			"¿Seguro que deseas eliminar " + ejercicio.getNombre() + "?",
    			"Confirmar eliminacion", JOptionPane.YES_NO_OPTION, 
    			JOptionPane.WARNING_MESSAGE);
    	if(confirmacion != JOptionPane.YES_OPTION) {
    		return;
    	}
    	
    	//Eliminar el ejercicio y guardar los cambios
    	if(VentanaRegistro.eliminarEjercicio(entrenamiento, ejercicio)) {
    		
    		//actualizar la tabla
    		cargarEntrenamientos();
    		JOptionPane.showMessageDialog(this, "Ejercicio eliminado correctamente");
    		
    	}
    	
	}

    private void cargarEntrenamientos() {

        // Limpiar la tabla y las listas auxiliares
        modeloTabla.setRowCount(0);
        entrenamientosTabla.clear();
        ejerciciosTabla.clear();

        // Recuperar los entrenamientos registrados
        List<Entrenamiento> lista = VentanaRegistro.obtenerEntrenamientos();

        for (Entrenamiento entrenamiento : lista) {
            for (Ejercicio ejercicio : entrenamiento.getEjerciciosRealizados()) {

                Object[] fila = {
                    ejercicio.getNombre(),
                    ejercicio.getGrupoMuscular(),
                    ejercicio.getPesoKg(),
                    ejercicio.getSeries(),
                    ejercicio.getRepeticiones(),
                    entrenamiento.getFecha()
                };

                modeloTabla.addRow(fila);

                // Asociamos cada fila con sus objetos originales
                entrenamientosTabla.add(entrenamiento);
                ejerciciosTabla.add(ejercicio);
            }
        }
    }
}
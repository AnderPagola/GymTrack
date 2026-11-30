package gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.GridLayout;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.JTextField;
import javax.swing.BorderFactory;

import domain.Recursos;
import domain.Colores;


public class VentanaObjetivos extends JFrame {

	
	private static final long serialVersionUID = 1L;
	// VARIABLES
    private JButton btnActualizarFuerza;
    private JButton btnActualizarVolumen;
    private JButton btnActualizarPeso;
    private JButton btnAvisos;
    
    private JTextField txtObjetivoFuerza;
    private JTextField txtActualFuerza;

    private JTextField txtObjetivoVolumen;
    private JTextField txtActualVolumen;

    private JTextField txtObjetivoPeso;
    private JTextField txtActualPeso;

    private JProgressBar barraFuerza;
    private JProgressBar barraVolumen;
    private JProgressBar barraPeso;

    private JLabel lblEstadoFuerza;
    private JLabel lblEstadoVolumen;
    private JLabel lblEstadoPeso;

    public VentanaObjetivos() {

        setTitle("Objetivos");
        setSize(600, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        setLayout(new BorderLayout());

        
        
        // PANEL SUPERIOR

        JPanel panelSuperior = new JPanel(new BorderLayout());

        JLabel lblTitulo = new JLabel("OBJETIVOS", JLabel.CENTER);

        btnAvisos = new JButton("Avisos");
        btnAvisos.setBackground(Color.RED);
        btnAvisos.addActionListener(e->{
        	VentanaAvisos avisos=new VentanaAvisos();
        	this.dispose();
        	avisos.setVisible(true);
        });

        // Crear el reloj digital
        JLabel reloj = Recursos.crearReloj();
        reloj.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 20));

        // Añadir el reloj en la parte superior
        panelSuperior.add(reloj, BorderLayout.NORTH);

        // Añadir el título y el botón de avisos
        panelSuperior.add(lblTitulo, BorderLayout.CENTER);
        panelSuperior.add(btnAvisos, BorderLayout.EAST);

        // Añadir el panel superior a la ventana
        add(panelSuperior, BorderLayout.NORTH);

        // PANEL CENTRAL

        JPanel panelCentral = new JPanel();
        panelCentral.setLayout(new GridLayout(3, 1, 10, 10));

        // FUERZA

        JPanel panelFuerza = new JPanel(new GridLayout(5, 2));

        panelFuerza.add(new JLabel("Valor objetivo:"));
        txtObjetivoFuerza = new JTextField();
        panelFuerza.add(txtObjetivoFuerza);

        panelFuerza.add(new JLabel("Valor actual:"));
        txtActualFuerza = new JTextField();
        panelFuerza.add(txtActualFuerza);

        panelFuerza.add(new JLabel("Progreso:"));

        barraFuerza = new JProgressBar(0, 100);
        barraFuerza.setStringPainted(true);
        panelFuerza.add(barraFuerza);

        panelFuerza.add(new JLabel("Estado:"));
        lblEstadoFuerza = new JLabel("Pendiente");
        panelFuerza.add(lblEstadoFuerza);

        btnActualizarFuerza = new JButton("Actualizar");
        panelFuerza.add(btnActualizarFuerza);
     
        
        panelFuerza.add(new JLabel("FUERZA"));

        // VOLUMEN

        JPanel panelVolumen = new JPanel(new GridLayout(5, 2));

        panelVolumen.add(new JLabel("Valor objetivo:"));
        txtObjetivoVolumen = new JTextField();
        panelVolumen.add(txtObjetivoVolumen);

        panelVolumen.add(new JLabel("Valor actual:"));
        txtActualVolumen = new JTextField();
        panelVolumen.add(txtActualVolumen);

        panelVolumen.add(new JLabel("Progreso:"));

        barraVolumen = new JProgressBar(0, 100);
        barraVolumen.setStringPainted(true);
        panelVolumen.add(barraVolumen);

        panelVolumen.add(new JLabel("Estado:"));
        lblEstadoVolumen = new JLabel("Pendiente");
        panelVolumen.add(lblEstadoVolumen);

        btnActualizarVolumen = new JButton("Actualizar");
        panelVolumen.add(btnActualizarVolumen);

        
        panelVolumen.add(new JLabel("VOLUMEN"));

        // PESO

        JPanel panelPeso = new JPanel(new GridLayout(5, 2));

        panelPeso.add(new JLabel("Valor objetivo:"));
        txtObjetivoPeso = new JTextField();
        panelPeso.add(txtObjetivoPeso);

        panelPeso.add(new JLabel("Valor actual:"));
        txtActualPeso = new JTextField();
        panelPeso.add(txtActualPeso);

        panelPeso.add(new JLabel("Progreso:"));

        barraPeso = new JProgressBar(0, 100);
        barraPeso.setStringPainted(true);
        panelPeso.add(barraPeso);

        panelPeso.add(new JLabel("Estado:"));
        lblEstadoPeso = new JLabel("Pendiente");
        panelPeso.add(lblEstadoPeso);

        btnActualizarPeso = new JButton("Actualizar");
        panelPeso.add(btnActualizarPeso);

        
        panelPeso.add(new JLabel("PESO"));
        
        //AÑADIR A PANEL 
        panelCentral.add(panelFuerza);
        panelCentral.add(panelVolumen);
        panelCentral.add(panelPeso);

        add(panelCentral, BorderLayout.CENTER);

        // PANEL INFERIOR

        JPanel panelInferior = new JPanel(new GridLayout(1,5));

        JButton btnProgreso = new JButton("Progreso");
        JButton btnRutinas = new JButton("Mis rutinas");
        JButton btnHistorial = new JButton("Historial");
        JButton btnEstadisticas = new JButton("Estadísticas");
        JButton btnObjetivos = new JButton("Objetivos");
        btnObjetivos.setEnabled(false);
        

        // COLOR DE FONDO 
        panelSuperior.setBackground(Color.BLACK);
        panelCentral.setBackground(Color.BLACK);
        panelFuerza.setBackground(Color.BLACK);
        panelVolumen.setBackground(Color.BLACK);
        panelPeso.setBackground(Color.BLACK);
        
        panelInferior.add(btnProgreso);
        panelInferior.add(btnRutinas);
        panelInferior.add(btnHistorial);
        panelInferior.add(btnEstadisticas);
        panelInferior.add(btnObjetivos);

        add(panelInferior, BorderLayout.SOUTH);

        add(Recursos.crearPanelSur(this, "Objetivos"), BorderLayout.SOUTH);

        // LISTENERS
        btnAvisos.addActionListener(e -> {
            new VentanaAvisos();
        });
        
        btnActualizarFuerza.addActionListener(e -> {
            actualizarObjetivo(
                    txtObjetivoFuerza,
                    txtActualFuerza,
                    barraFuerza,
                    lblEstadoFuerza);
        });

        btnActualizarVolumen.addActionListener(e -> {
            actualizarObjetivo(
                    txtObjetivoVolumen,
                    txtActualVolumen,
                    barraVolumen,
                    lblEstadoVolumen);
        });

        btnActualizarPeso.addActionListener(e -> {
            actualizarObjetivo(
                    txtObjetivoPeso,
                    txtActualPeso,
                    barraPeso,
                    lblEstadoPeso);
        });
        
        // COLOR DE LETRA
        getContentPane().setBackground(Color.BLACK);

        panelSuperior.setBackground(Color.BLACK);
        panelCentral.setBackground(Color.BLACK);
        panelFuerza.setBackground(Color.BLACK);
        panelVolumen.setBackground(Color.BLACK);
        panelPeso.setBackground(Color.BLACK);

        cambiarColorLabels(this);
        
        reloj.setForeground(Colores.DORADO.getColor());
        
        Recursos.configurarAtajoCerrar(this);
        setVisible(true);
    }
    
    // METODO AUXILIAR PARA DARLE FUNCIONALIDAD A LA BARRA DE PROGRESO
    private void actualizarObjetivo(JTextField txtObjetivo,
            JTextField txtActual,
            JProgressBar barra,
            JLabel estado) {

    	try {
    		
    		int objetivo = Integer.parseInt(txtObjetivo.getText());
    		int actual = Integer.parseInt(txtActual.getText());
    		
    		if (objetivo <= 0) {
    			
    			JOptionPane.showMessageDialog(this, "El objetivo debe ser mayor que 0");
    			return;
    		}
    		
    		int porcentaje = (actual * 100) / objetivo;
    		
    		if (porcentaje > 100) {
    			porcentaje = 100;
    		}
    		
    		final int destino = porcentaje;
    		
    		Thread hilo = new Thread(() -> {
    			
    			int inicio = barra.getValue();
    			
    			if (inicio < destino) {
    				
    				for (int i = inicio; i <= destino; i++) {
    					
    					barra.setValue(i);
    					
    					try {
    						Thread.sleep(15);
    					} catch (InterruptedException e) {
    						e.printStackTrace();
    					}
    				}
    				
    			} else {
    				
    				for (int i = inicio; i >= destino; i--) {
    					
    					barra.setValue(i);
    					
    					try {
    						Thread.sleep(15);
    					} catch (InterruptedException e) {
    						e.printStackTrace();
    					}
    				}
    			}
    			
    			if (destino < 40) {

    			    estado.setText("Bajo");
    			    barra.setForeground(Color.RED);

    			} else if (destino < 80) {

    			    estado.setText("En progreso");
    			    barra.setForeground(Color.ORANGE);

    			} else {

    			    estado.setText("Completado");
    			    barra.setForeground(Color.GREEN);
    			}
    		});

    		hilo.start();
    		
    	} catch (NumberFormatException e) {
    		
    		JOptionPane.showMessageDialog(this, "Introduce valores numéricos válidos");
    	}
    }
    
    private void cambiarColorLabels(java.awt.Container contenedor) {

        for (java.awt.Component c : contenedor.getComponents()) {

            if (c instanceof JLabel) {
                ((JLabel) c).setForeground(Color.WHITE);
            }

            if (c instanceof java.awt.Container) {
                cambiarColorLabels((java.awt.Container) c);
            }
        }
    }
}


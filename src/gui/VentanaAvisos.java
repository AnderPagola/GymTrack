package gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.GridLayout;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.BorderFactory;

import domain.Recursos;
import domain.Colores;


public class VentanaAvisos extends JFrame {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private JButton btnEntrenamiento;
    private JButton btnAgua;
    private JButton btnDormir;
    private JButton btnRecord;

    public VentanaAvisos() {

        setTitle("Avisos y Recordatorios");
        setSize(600, 440);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        setLayout(new BorderLayout());
        
        // ICONOS
        ImageIcon iconoCompletadoOriginal = new ImageIcon("resources/cara_sonriente.jpg");
        ImageIcon iconoNoCompletadoOriginal = new ImageIcon("resources/cara_triste_roja.png");
        
        ImageIcon iconoCompletado = new ImageIcon(iconoCompletadoOriginal.getImage().getScaledInstance(32, 32, java.awt.Image.SCALE_SMOOTH));
        ImageIcon iconoNoCompletado = new ImageIcon(iconoNoCompletadoOriginal.getImage().getScaledInstance(32, 32, java.awt.Image.SCALE_SMOOTH));

        // Crear el panel superior
        JPanel panelSuperior = new JPanel(new BorderLayout());
        panelSuperior.setBackground(Colores.NEGRO_CARBON.getColor());

        // Crear el reloj digital
        JLabel reloj = Recursos.crearReloj();
        reloj.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 20));

        // Crear el título de la ventana
        JLabel lblTitulo = new JLabel("AVISOS Y RECORDATORIOS", JLabel.CENTER);
        lblTitulo.setForeground(Colores.BLANCO_CALIDO.getColor());
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));

        // Añadir el reloj arriba y el título debajo
        panelSuperior.add(reloj, BorderLayout.NORTH);
        panelSuperior.add(lblTitulo, BorderLayout.CENTER);

        // Añadir el panel superior a la ventana
        add(panelSuperior, BorderLayout.NORTH);

        JPanel panelAvisos = new JPanel();
        panelAvisos.setLayout(new GridLayout(4, 2, 10, 10));

        panelAvisos.add(new JLabel("Organizar el entrenamiento de mañana"));
        btnEntrenamiento = new JButton("No completado");
        btnEntrenamiento.setIcon(iconoNoCompletado);
        btnEntrenamiento.setBackground(Color.RED);
        panelAvisos.add(btnEntrenamiento);

        panelAvisos.add(new JLabel("Beber al menos 2 litros de agua"));
        btnAgua = new JButton("No completado");
        btnAgua.setIcon(iconoNoCompletado);
        btnAgua.setBackground(Color.RED);
        panelAvisos.add(btnAgua);

        panelAvisos.add(new JLabel("Dormir 8 horas"));
        btnDormir = new JButton("No completado");
        btnDormir.setIcon(iconoNoCompletado);
        btnDormir.setBackground(Color.RED);
        panelAvisos.add(btnDormir);

        panelAvisos.add(new JLabel("Nuevo récord personal"));
        btnRecord = new JButton("No completado");
        btnRecord.setIcon(iconoNoCompletado);
        btnRecord.setBackground(Color.RED);
        panelAvisos.add(btnRecord);

        add(panelAvisos, BorderLayout.CENTER);

        JPanel panelInferior = new JPanel();

    
        JButton btnProgreso = new JButton("Progreso");
        JButton btnRutinas = new JButton("Mis rutinas");
        JButton btnHistorial = new JButton("Historial");
        JButton btnEstadisticas = new JButton("Estadísticas");
        JButton btnObjetivo = new JButton("Objetivos");

        panelInferior.add(btnProgreso);
        panelInferior.add(btnRutinas);
        panelInferior.add(btnHistorial);
        panelInferior.add(btnEstadisticas);
        panelInferior.add(btnObjetivo);

        add(panelInferior, BorderLayout.SOUTH);

        // CAMBIAR ESTADO

        btnEntrenamiento.addActionListener(e -> {
            if (btnEntrenamiento.getText().equals("No completado")) {
                btnEntrenamiento.setText("Completado");
                btnEntrenamiento.setIcon(iconoCompletado);
                btnEntrenamiento.setBackground(Color.GREEN);
            } else {
                btnEntrenamiento.setText("No completado");
                btnEntrenamiento.setIcon(iconoNoCompletado);
                btnEntrenamiento.setBackground(Color.RED);
            }
        });

        btnAgua.addActionListener(e -> {
            if (btnAgua.getText().equals("No completado")) {
                btnAgua.setText("Completado");
                btnAgua.setIcon(iconoCompletado);
                btnAgua.setBackground(Color.GREEN);
            } else {
                btnAgua.setText("No completado");
                btnAgua.setIcon(iconoNoCompletado);
                btnAgua.setBackground(Color.RED);
            }
        });

        btnDormir.addActionListener(e -> {
            if (btnDormir.getText().equals("No completado")) {
                btnDormir.setText("Completado");
                btnDormir.setIcon(iconoCompletado);
                btnDormir.setBackground(Color.GREEN);
            } else {
                btnDormir.setText("No completado");
                btnDormir.setIcon(iconoNoCompletado);
                btnDormir.setBackground(Color.RED);
            }
        });

        btnRecord.addActionListener(e -> {
            if (btnRecord.getText().equals("No completado")) {
                btnRecord.setText("Completado");
                btnRecord.setIcon(iconoCompletado);
                btnRecord.setBackground(Color.GREEN);
            } else {
                btnRecord.setText("No completado");
                btnRecord.setIcon(iconoNoCompletado);
                btnRecord.setBackground(Color.RED);
            }
        });

        add(Recursos.crearPanelSur(this, ""), BorderLayout.SOUTH);

        // CAMBIO DE COLOR 
        getContentPane().setBackground(Color.BLACK);

        panelAvisos.setBackground(Color.BLACK);
        panelInferior.setBackground(Color.BLACK);

        lblTitulo.setForeground(Color.WHITE);

        cambiarColorLabels(this);
        
        Recursos.configurarAtajoCerrar(this);
        setVisible(true);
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
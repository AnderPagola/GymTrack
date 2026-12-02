package gui;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.Image;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

public class RuletaFotos extends JFrame {

    private static final long serialVersionUID = 1L;

    private JLabel foto;

    private JButton iniciar = new JButton("Iniciar");
    private JButton parar = new JButton("Parar");

    private boolean girando = false;

    private ImageIcon[] fotos = {
            cargarImagen("resources/sentadilla.png"),
            cargarImagen("resources/pesomuerto.png"),
            cargarImagen("resources/banca.png"),
            cargarImagen("resources/dominadas.png")
    };

    public RuletaFotos() {

        setTitle("Ruleta");
        setSize(400, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        foto = new JLabel(fotos[0]);
        foto.setHorizontalAlignment(SwingConstants.CENTER);

        JPanel centro = new JPanel(new BorderLayout());
        centro.add(foto, BorderLayout.CENTER);

        JPanel controles = new JPanel();
        controles.add(iniciar);
        controles.add(parar);

        parar.setEnabled(false);

        iniciar.addActionListener(e -> startGame());

        parar.addActionListener(e -> stopGame());

        // MENÚ INFERIOR
        JPanel menu = new JPanel(new GridLayout(1, 5));

        JButton progreso = new JButton("Progreso");
        JButton rutinas = new JButton("Rutinas");
        JButton historial = new JButton("Historial");
        JButton estadisticas = new JButton("Stats");
        JButton objetivos = new JButton("Objetivos");

        menu.add(progreso);
        menu.add(rutinas);
        menu.add(historial);
        menu.add(estadisticas);
        menu.add(objetivos);

        progreso.addActionListener(e -> {
            dispose();
            new VentanaSeguimiento();
        });

        rutinas.addActionListener(e -> {
            dispose();
            new VentanaRutina();
        });

        historial.addActionListener(e -> {
            dispose();
            new Historial();
        });

        estadisticas.addActionListener(e -> {
            dispose();
            new VentanaEstadisticas();
        });

        objetivos.addActionListener(e -> {
            dispose();
            new VentanaObjetivos();
        });

        JPanel sur = new JPanel(new BorderLayout());
        sur.add(controles, BorderLayout.NORTH);
        sur.add(menu, BorderLayout.SOUTH);

        add(centro, BorderLayout.CENTER);
        add(sur, BorderLayout.SOUTH);

        setVisible(true);
    }

    private void startGame() {

        iniciar.setEnabled(false);
        parar.setEnabled(true);

        girando = true;

        Thread hilo = new Thread(() -> {

            int i = 0;

            while (girando) {

                foto.setIcon(fotos[i]);

                i++;

                if (i == fotos.length) {
                    i = 0;
                }

                try {
                    Thread.sleep(200);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        });

        hilo.start();
    }

    private void stopGame() {

        girando = false;

        iniciar.setEnabled(true);
        parar.setEnabled(false);
    }
    
    private ImageIcon cargarImagen(String ruta) {

        ImageIcon icono = new ImageIcon(ruta);

        Image imagen = icono.getImage().getScaledInstance(
                250, 250,
                Image.SCALE_SMOOTH);

        return new ImageIcon(imagen);
    }
}
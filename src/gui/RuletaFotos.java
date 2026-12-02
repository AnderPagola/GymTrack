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

import domain.Colores;
import domain.Recursos;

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
        getContentPane().setBackground(Colores.NEGRO_CARBON.getColor());
        
        // LA HORA
        JLabel reloj = Recursos.crearReloj();

        JPanel panelHora = new JPanel(new BorderLayout());
        panelHora.setBackground(Colores.NEGRO_CARBON.getColor());

        panelHora.add(reloj, BorderLayout.EAST);

        add(panelHora, BorderLayout.NORTH);

        foto = new JLabel(fotos[0]);
        foto.setHorizontalAlignment(SwingConstants.CENTER);

        JPanel centro = new JPanel(new BorderLayout());
        centro.add(foto, BorderLayout.CENTER);

        JPanel controles = new JPanel();
        controles.add(iniciar);
        controles.add(parar);

        parar.setEnabled(false);

        iniciar.addActionListener(e -> startGame());
        iniciar.setBackground(Colores.DORADO.getColor());
        iniciar.setForeground(Colores.BLANCO_CALIDO.getColor());
        
        parar.addActionListener(e -> stopGame());
        parar.setBackground(Colores.DORADO.getColor());
        parar.setForeground(Colores.BLANCO_CALIDO.getColor());
        
        // MENÚ INFERIOR
        Recursos.crearPanelSur(this, "Ruleta");

        JPanel sur = new JPanel(new BorderLayout());
        JPanel menu = Recursos.crearPanelSur(this, "Ruleta");
        sur.add(controles, BorderLayout.NORTH);
        sur.add(menu, BorderLayout.SOUTH);

        
        centro.setBackground(Colores.NEGRO_CARBON.getColor());
        menu.setBackground(Colores.NEGRO_CARBON.getColor());
        
        controles.setBackground(Colores.NEGRO_CARBON.getColor());
        sur.setBackground(Colores.NEGRO_CARBON.getColor());

        foto.setOpaque(true);
        foto.setBackground(Colores.NEGRO_CARBON.getColor());
        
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
package gui;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.ListSelectionModel;
import javax.swing.SwingConstants;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import javax.swing.JLabel;

import domain.Colores;
import domain.Ejercicio;
import domain.Entrenamiento;
import domain.GrupoMuscular;
import domain.Recursos;

public class Historial extends JFrame {
    private static final long serialVersionUID = 1L;

    private int diaI = 8;
    private JTable tablaCalendario;
    private DefaultTableModel modeloTabla;
    private JPanel panelcentro;
    private List<Entrenamiento> listaEntrenamientos = new ArrayList<>();

    public Historial() {
        setTitle("Historial y evolucion");
        setSize(600, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(Colores.NEGRO_CARBON.getColor());

        cargarEntrenamientos();

        JPanel panelnorth = new JPanel();
        TitledBorder bordeNorte = BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(Colores.DORADO.getColor()),
            "Mis Entrenamientos"
        );
        bordeNorte.setTitleColor(Colores.DORADO.getColor());
        bordeNorte.setTitleFont(new Font("Arial", Font.BOLD, 14));
        panelnorth.setBorder(bordeNorte);
        panelnorth.setBackground(Colores.NEGRO_CARBON.getColor());
        panelnorth.setPreferredSize(new Dimension(0, 140));
        panelnorth.setLayout(new BorderLayout(0, 8));

        String[] columnas = {"L", "M", "M", "J", "V", "S", "D"};

        Object[][] datos = {
            {
                String.valueOf(diaI),
                String.valueOf(diaI + 1),
                String.valueOf(diaI + 2),
                String.valueOf(diaI + 3),
                String.valueOf(diaI + 4),
                String.valueOf(diaI + 5),
                String.valueOf(diaI + 6)
            }
        };

        modeloTabla = new DefaultTableModel(datos, columnas) {
            private static final long serialVersionUID = 1L;

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tablaCalendario = new JTable(modeloTabla);
        tablaCalendario.setRowHeight(40);
        tablaCalendario.setFont(new Font("Arial", Font.BOLD, 16));
        tablaCalendario.setBackground(Colores.GRIS_OSCURO.getColor());
        tablaCalendario.setForeground(Colores.BLANCO_CALIDO.getColor());
        tablaCalendario.setGridColor(Colores.GRIS_PLATA.getColor());
        tablaCalendario.setSelectionBackground(Colores.DORADO.getColor());
        tablaCalendario.setSelectionForeground(Colores.NEGRO_CARBON.getColor());

        DefaultTableCellRenderer centrado = new DefaultTableCellRenderer();
        centrado.setHorizontalAlignment(SwingConstants.CENTER);

        for (int i = 0; i < tablaCalendario.getColumnCount(); i++) {
            tablaCalendario.getColumnModel()
                           .getColumn(i)
                           .setCellRenderer(centrado);
        }

        JTableHeader header = tablaCalendario.getTableHeader();
        header.setBackground(Colores.NEGRO_CARBON.getColor());
        header.setForeground(Colores.DORADO.getColor());
        header.setFont(new Font("Arial", Font.BOLD, 14));
        ((DefaultTableCellRenderer) header.getDefaultRenderer())
                .setHorizontalAlignment(SwingConstants.CENTER);

        tablaCalendario.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JScrollPane scroll = new JScrollPane(tablaCalendario);
        scroll.getViewport().setBackground(Colores.GRIS_OSCURO.getColor());
        scroll.setBorder(BorderFactory.createLineBorder(Colores.GRIS_OSCURO.getColor()));
        panelnorth.add(scroll, BorderLayout.CENTER);

        JButton botonantes = new JButton("Semana pasada");
        JButton botonactual = new JButton("Semana actual");
        JButton botondespues = new JButton("Semana siguente");
        estilizarBotonDorado(botonantes);
        estilizarBotonDorado(botonactual);
        estilizarBotonDorado(botondespues);

        botonantes.addActionListener(e -> {
            diaI -= 7;
            if (diaI < 1) {
                diaI += 7;
                JOptionPane.showMessageDialog(
                    this,
                    "No puedes retroceder más",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
                );
            } else {
                actualizarSemana();
            }
        });

        botondespues.addActionListener(e -> {
            diaI += 7;
            if (diaI > 22) {
                diaI -= 7;
                JOptionPane.showMessageDialog(
                    this,
                    "No puedes avanzar más",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
                );
            } else {
                actualizarSemana();
            }
        });

        botonactual.addActionListener(e -> {
            diaI = 8;
            actualizarSemana();
        });

        JPanel panelsur2 = new JPanel();
        panelsur2.setBackground(Colores.NEGRO_CARBON.getColor());
        panelsur2.setLayout(new GridLayout(1, 3, 20, 20));
        panelsur2.add(botonantes);
        panelsur2.add(botonactual);
        panelsur2.add(botondespues);
        panelnorth.add(panelsur2, BorderLayout.SOUTH);

        panelcentro = new JPanel();
        panelcentro.setLayout(new BoxLayout(panelcentro, BoxLayout.Y_AXIS));
        panelcentro.setBackground(Colores.GRIS_OSCURO.getColor());
        panelcentro.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));
        
        tablaCalendario.setRowSelectionAllowed(true);
        tablaCalendario.setColumnSelectionAllowed(true);
        tablaCalendario.setCellSelectionEnabled(true);

        mostrarEntrenamiento(0);

        tablaCalendario.getColumnModel()
                       .getSelectionModel()
                       .addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int columna = tablaCalendario.getSelectedColumn();
                if (columna != -1) {
                    mostrarEntrenamiento(columna);
                }
            }
        });

        // Crear el panel superior
        JPanel panelSuperior = new JPanel(new BorderLayout());
        panelSuperior.setBackground(Colores.NEGRO_CARBON.getColor());

        // Crear el reloj digital
        JLabel reloj = Recursos.crearReloj();
        reloj.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 20));

        // Añadir el reloj encima del calendario
        panelSuperior.add(reloj, BorderLayout.NORTH);
        panelSuperior.add(panelnorth, BorderLayout.CENTER);

        // Organización de la ventana
        add(panelSuperior, BorderLayout.NORTH);
        add(panelcentro, BorderLayout.CENTER);
        add(Recursos.crearPanelSur(this, "Historial"), BorderLayout.SOUTH);

        Recursos.configurarAtajoCerrar(this);
        setVisible(true);        
    }

    private void cargarEntrenamientos() {
        Entrenamiento lunes = new Entrenamiento(LocalDate.of(2026, 11, 8), "Entrenamiento Pierna", GrupoMuscular.PIERNA, 65, false);
        lunes.agregarEjercicio(new Ejercicio("Sentadillas", GrupoMuscular.PIERNA, false));
        lunes.agregarEjercicio(new Ejercicio("Prensa", GrupoMuscular.PIERNA, false));
        lunes.agregarEjercicio(new Ejercicio("Extensiones", GrupoMuscular.PIERNA, true));
        listaEntrenamientos.add(lunes);

        Entrenamiento martes = new Entrenamiento(LocalDate.of(2026, 11, 9), "Entrenamiento Pecho", GrupoMuscular.PECHO, 55, false);
        martes.agregarEjercicio(new Ejercicio("Press banca", GrupoMuscular.PECHO, false));
        martes.agregarEjercicio(new Ejercicio("Press inclinado", GrupoMuscular.PECHO, true));
        martes.agregarEjercicio(new Ejercicio("Aperturas", GrupoMuscular.PECHO, true));
        listaEntrenamientos.add(martes);

        Entrenamiento miercoles = new Entrenamiento(LocalDate.of(2026, 11, 10), "Entrenamiento Espalda", GrupoMuscular.ESPALDA, 60, true);
        miercoles.agregarEjercicio(new Ejercicio("Dominadas", GrupoMuscular.ESPALDA, true));
        miercoles.agregarEjercicio(new Ejercicio("Remo superior", GrupoMuscular.ESPALDA, true));
        miercoles.agregarEjercicio(new Ejercicio("Remo en polea", GrupoMuscular.ESPALDA, true));
        listaEntrenamientos.add(miercoles);

        Entrenamiento jueves = new Entrenamiento(LocalDate.of(2026, 11, 11), "Entrenamiento Hombro", GrupoMuscular.HOMBRO, 50, true);
        jueves.agregarEjercicio(new Ejercicio("Press francés", GrupoMuscular.HOMBRO, true));
        jueves.agregarEjercicio(new Ejercicio("Laterales", GrupoMuscular.HOMBRO, true));
        listaEntrenamientos.add(jueves);

        Entrenamiento viernes = new Entrenamiento(LocalDate.of(2026, 11, 12), "Entrenamiento Brazos", GrupoMuscular.BRAZOS, 45, false);
        viernes.agregarEjercicio(new Ejercicio("Curl predicador", GrupoMuscular.BRAZOS, true));
        viernes.agregarEjercicio(new Ejercicio("Curl Martillo", GrupoMuscular.BRAZOS, true));
        viernes.agregarEjercicio(new Ejercicio("Francés", GrupoMuscular.BRAZOS, true));
        viernes.agregarEjercicio(new Ejercicio("Extensiones en polea", GrupoMuscular.BRAZOS, true));
        listaEntrenamientos.add(viernes);

        Entrenamiento sabado = new Entrenamiento(LocalDate.of(2026, 11, 13), "Cardio", GrupoMuscular.CARDIO, 40, true);
        sabado.agregarEjercicio(new Ejercicio("Correr", GrupoMuscular.CARDIO, true));
        sabado.agregarEjercicio(new Ejercicio("Andar en cuesta", GrupoMuscular.CARDIO, true));
        listaEntrenamientos.add(sabado);

        Entrenamiento domingo = new Entrenamiento(LocalDate.of(2026, 11, 14), "Descanso", GrupoMuscular.DESCANSO, 0, true);
        listaEntrenamientos.add(domingo);
    }

    private void actualizarSemana() {
        for (int i = 0; i < 7; i++) {
            modeloTabla.setValueAt(
                String.valueOf(diaI + i),
                0,
                i
            );
        }
        int columna = tablaCalendario.getSelectedColumn();
        mostrarEntrenamiento(columna != -1 ? columna : 0);
    }
    //Funcion ayudada con IA
    private void mostrarEntrenamiento(int columna) {
        int diaSeleccionado = diaI + columna;
        Entrenamiento encontrado = null;

        for (Entrenamiento e : listaEntrenamientos) {
            if (e.getFecha().getDayOfMonth() == diaSeleccionado) {
                encontrado = e;
                break;
            }
        }

        panelcentro.removeAll();

        if (encontrado != null) {
            JLabel lblTitulo = new JLabel(encontrado.getTitulo());
            lblTitulo.setFont(new Font("Arial", Font.BOLD, 22));
            lblTitulo.setForeground(Colores.DORADO.getColor());
            lblTitulo.setAlignmentX(Component.LEFT_ALIGNMENT);
            panelcentro.add(lblTitulo);
            panelcentro.add(Box.createVerticalStrut(15));

            if (encontrado.getGrupo() == GrupoMuscular.DESCANSO || encontrado.getEjerciciosRealizados().isEmpty()) {
                JLabel lblDescanso = new JLabel("Día de recuperación activa o descanso total.");
                lblDescanso.setFont(new Font("Arial", Font.ITALIC, 16));
                lblDescanso.setForeground(Colores.GRIS_PLATA.getColor());
                lblDescanso.setAlignmentX(Component.LEFT_ALIGNMENT);
                panelcentro.add(lblDescanso);
            } else {
                for (Ejercicio ej : encontrado.getEjerciciosRealizados()) {
                    JCheckBox chkEjercicio = crearCheckBoxEstilizado(ej.getNombre(), ej.isCompletado());
                    chkEjercicio.addMouseListener(new MouseAdapter() {
                        @Override
                        public void mouseReleased(MouseEvent e) {
                            boolean nuevoEstado = chkEjercicio.isSelected();
                            int respuesta = JOptionPane.showConfirmDialog(
                                Historial.this,
                                "¿Estás seguro de que quieres cambiar el estado de \"" + ej.getNombre() + "\"?",
                                "Confirmar cambio",
                                JOptionPane.OK_CANCEL_OPTION,
                                JOptionPane.QUESTION_MESSAGE
                            );

                            if (respuesta == JOptionPane.OK_OPTION) {
                                ej.setCompletado(nuevoEstado);
                            } else {
                                chkEjercicio.setSelected(!nuevoEstado);
                            }
                        }
                    });
                    panelcentro.add(chkEjercicio);
                    panelcentro.add(Box.createVerticalStrut(8));
                }

                panelcentro.add(Box.createVerticalStrut(15));

                final Entrenamiento sesionActual = encontrado;
                JCheckBox chkMarca = crearCheckBoxEstilizado("Mejor que último entrenamiento", sesionActual.isSuperoMarcaAnterior());
                    chkMarca.setFont(new Font("Arial", Font.BOLD, 16));
                    chkMarca.setForeground(Colores.DORADO.getColor());
                    chkMarca.addMouseListener(new MouseAdapter() {
                        @Override
                        public void mouseReleased(MouseEvent e) {
                            boolean nuevoEstado = chkMarca.isSelected();
                            int respuesta = JOptionPane.showConfirmDialog(
                                Historial.this,
                                "¿Estás seguro de que quieres cambiar el estado de la marca personal?",
                                "Confirmar cambio",
                                JOptionPane.OK_CANCEL_OPTION,
                                JOptionPane.QUESTION_MESSAGE
                            );

                            if (respuesta == JOptionPane.OK_OPTION) {
                                sesionActual.setSuperoMarcaAnterior(nuevoEstado);
                            } else {
                                chkMarca.setSelected(!nuevoEstado);
                            }
                        }
                    });
                    panelcentro.add(chkMarca);
            }
            
        } else {
            JLabel lblSinDatos = new JLabel("Día " + diaSeleccionado + " - Sin entrenamiento registrado.");
            lblSinDatos.setFont(new Font("Arial", Font.PLAIN, 18));
            lblSinDatos.setForeground(Colores.GRIS_PLATA.getColor());
            lblSinDatos.setAlignmentX(Component.LEFT_ALIGNMENT);
            panelcentro.add(lblSinDatos);
        }

        panelcentro.revalidate();
        panelcentro.repaint();
    }
    private void estilizarBotonDorado(JButton boton) {
        boton.setBackground(Colores.DORADO.getColor());
        boton.setForeground(Colores.NEGRO_CARBON.getColor());
        boton.setFont(new Font("Arial", Font.BOLD, 13));
        boton.setFocusPainted(false);
        boton.setBorder(BorderFactory.createEmptyBorder(6, 10, 6, 10));
    }
    private JCheckBox crearCheckBoxEstilizado(String texto, boolean seleccionado) {
        JCheckBox check = new JCheckBox(texto, seleccionado);
        check.setFont(new Font("Arial", Font.PLAIN, 17));
        check.setBackground(Colores.GRIS_OSCURO.getColor());
        check.setForeground(Colores.BLANCO_CALIDO.getColor());
        check.setFocusPainted(false);
        check.setAlignmentX(Component.LEFT_ALIGNMENT);
        return check;
    }
}
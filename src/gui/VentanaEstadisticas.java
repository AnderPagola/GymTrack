package gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.image.BufferedImage;

import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;

import domain.Colores;
import domain.Recursos;

public class VentanaEstadisticas extends JFrame {
	
	private JPanel panelContenido = new JPanel();
	private JLabel label = new JLabel("");
	
	private JButton progreso = new JButton("Progreso");
	private JButton rutina = new JButton("Mis rutinas");
	private JButton historial = new JButton("Historial");
	private JButton stats = new JButton("Estadísticas");
	private JButton objetivos = new JButton("Objetivos");

	
	public VentanaEstadisticas() {
		setSize(600,600);
		setTitle("Estadisticas");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLocationRelativeTo(null);
		setVisible(true);
		setLayout(new BorderLayout());
		
		//Panel norte
		// Crear el panel superior
		JPanel panelNorte = new JPanel(new BorderLayout());
		panelNorte.setBackground(Colores.NEGRO_CARBON.getColor());
		panelNorte.setPreferredSize(new Dimension(400, 130));

		// Crear el reloj digital
		JLabel reloj = Recursos.crearReloj();
		reloj.setBorder(BorderFactory.createEmptyBorder(10, 10, 0, 20));

		// Crear el título de la ventana
		JLabel texto = new JLabel("Estadísticas");
		texto.setHorizontalAlignment(SwingConstants.CENTER);
		texto.setVerticalAlignment(SwingConstants.CENTER);
		texto.setFont(new Font("Arial", Font.BOLD, 50));
		texto.setForeground(Colores.BLANCO_CALIDO.getColor());

		// Añadir el reloj arriba y el título en el centro
		panelNorte.add(reloj, BorderLayout.NORTH);
		panelNorte.add(texto, BorderLayout.CENTER);

		// Añadir el panel superior a la ventana
		add(panelNorte, BorderLayout.NORTH);
		
		
		
		add(Recursos.crearPanelSur(this, "Estadísticas"), BorderLayout.SOUTH);
		
		//Panel contenido
		JPanel panelGeneral = new JPanel();
		panelGeneral.setLayout(new BorderLayout());
		panelGeneral.setBackground(Colores.NEGRO_CARBON.getColor());
		add(panelGeneral, BorderLayout.CENTER);
		
		panelContenido.setLayout(new BorderLayout());
		panelContenido.setBackground(Colores.NEGRO_CARBON.getColor());
		label.setHorizontalAlignment(SwingConstants.CENTER);
		panelContenido.add(label, BorderLayout.NORTH);
		panelGeneral.add(panelContenido, BorderLayout.CENTER);
		
		//Icono de la portada
		ImageIcon icono = new ImageIcon("resources/icono_portada_stats.png");

		Image imagen = icono.getImage();
		int anchoOriginal = icono.getIconWidth();
		int altoOriginal = icono.getIconHeight();
		double escala = Math.min(420.0 / anchoOriginal, 420.0 / altoOriginal);

		int nuevoAncho = (int) (anchoOriginal * escala);
		int nuevoAlto = (int) (altoOriginal * escala);
		Image imagenReducida = imagen.getScaledInstance(nuevoAncho, nuevoAlto, Image.SCALE_SMOOTH);
		ImageIcon iconoPequeno = new ImageIcon(imagenReducida);

		JLabel lblIcono = new JLabel(iconoPequeno);
		lblIcono.setHorizontalAlignment(SwingConstants.CENTER);
		lblIcono.setVerticalAlignment(SwingConstants.CENTER);

		panelContenido.add(lblIcono, BorderLayout.CENTER);
		
		String[] stats = {
			"",
			"Volumen de la semana",
			"Tiempo entrenamiento",
			"Series y repeticiones",
			"Pesos",
			"Récords",
			"Progreso por músculo",
		};
		JComboBox<String> box = new JComboBox<>(stats);
		panelGeneral.add(box, BorderLayout.NORTH);
		
		box.addActionListener(e -> {
			String seleccion = (String) box.getSelectedItem();
			panelContenido.removeAll();
			
			if(seleccion.equals("")) {
				panelContenido.add(label, BorderLayout.NORTH);
			    panelContenido.add(lblIcono, BorderLayout.CENTER);
			} else if(seleccion.equals("Volumen de la semana")) {
				VolumenSemana();
//				label.setText("VOLUMEN DE LA SEMANA");
			} else if(seleccion.equals("Tiempo entrenamiento")) {
				TiempoEntrenamiento();
//				label.setText("TIEMPO ENTRENAMIENTO");
			} else if(seleccion.equals("Series y repeticiones")) {
				SeriesReps();
//				label.setText("SERIES Y REPETICIONES");
			} else if(seleccion.equals("Pesos")) {
				Pesos();
//				label.setText("PESOS");
			} else if(seleccion.equals("Récords")) {
				Records();
//				label.setText("RECORDS");
			} else if(seleccion.equals("Progreso por músculo")) {
				ProgresoMusculo();
//				label.setText("PROGRESO POR MÚSCULO");
			}
			//Estas dos funciones las he sacado con la IA
			panelContenido.revalidate();
			panelContenido.repaint();
		});
		Recursos.configurarAtajoCerrar(this);
		setVisible(true);
	}
	
	//Contenido de cada elección
///Volumen semana
	private void VolumenSemana() {
		JPanel panel = new JPanel();
		panel.setLayout(new GridLayout(3,1,5,5));
		panel.setBackground(Colores.NEGRO_CARBON.getColor());
		
		//1
		JLabel titulo = new JLabel("VOLUMEN DE LA SEMANA");
		titulo.setHorizontalAlignment(SwingConstants.CENTER);
		titulo.setVerticalAlignment(SwingConstants.CENTER);
		titulo.setFont(new Font("Arial", Font.BOLD, 20));
		titulo.setForeground(Colores.BLANCO_CALIDO.getColor());
		
		ImageIcon icono = new ImageIcon("resources/icono_volumen_semana.png");
		ImageIcon iconoBlanco = convertirIconoBlanco(icono);
		Image imagen = iconoBlanco.getImage().getScaledInstance(30, 30, Image.SCALE_SMOOTH);
		titulo.setIcon(new ImageIcon(imagen));
		titulo.setHorizontalTextPosition(SwingConstants.LEFT);
		titulo.setIconTextGap(12);
		
		//2
		JPanel panelVolumen = new JPanel();
		JLabel lblVolumen = new JLabel("Volumen");

//		panelVolumen.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Colores.DORADO.getColor(), 2), lblVolumen.getText()));
		TitledBorder bordeVolumen = BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Colores.DORADO.getColor(), 2), lblVolumen.getText());
		bordeVolumen.setTitleColor(Colores.BLANCO_CALIDO.getColor());
		panelVolumen.setBorder(bordeVolumen);
		
		panelVolumen.setLayout(new GridLayout(1,2));
		panelVolumen.setBackground(Colores.NEGRO_CARBON.getColor());
		
		JLabel volumen = new JLabel("Volumen total:");
		volumen.setForeground(Colores.BLANCO_CALIDO.getColor());
		volumen.setHorizontalAlignment(SwingConstants.LEFT);
		volumen.setVerticalAlignment(SwingConstants.CENTER);
		panelVolumen.add(volumen);
		
		JLabel cant = new JLabel("12.500kg");
		cant.setFont(new Font("Arial", Font.BOLD, 20));
		cant.setForeground(Colores.DORADO.getColor());
		panelVolumen.add(cant);
		
		//3
		JPanel panelCant = new JPanel();
		panelCant.setBackground(Colores.NEGRO_CARBON.getColor());
		panelCant.setLayout(new GridLayout(1,3,5,5));
		
		JLabel lblCant = new JLabel("Progreso");
		TitledBorder bordeCant = BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Colores.DORADO.getColor(), 2), lblCant.getText());
		bordeCant.setTitleColor(Colores.BLANCO_CALIDO.getColor());
		
		panelCant.setBorder(bordeCant);
		
		JLabel comparacion = new JLabel("Aumento de esta semana: ");
		comparacion.setHorizontalAlignment(SwingConstants.LEFT);
		comparacion.setVerticalAlignment(SwingConstants.CENTER);
		comparacion.setForeground(Colores.BLANCO_CALIDO.getColor());
		panelCant.add(comparacion);
		
		JLabel cantMas = new JLabel("500kg");
		cantMas.setFont(new Font("Arial", Font.BOLD, 20));
		cantMas.setForeground(Colores.DORADO.getColor());
		panelCant.add(cantMas);
		
		JLabel cantPor = new JLabel("+4%");
		cantPor.setFont(new Font("Arial", Font.BOLD, 20));
		cantPor.setForeground(Colores.DORADO.getColor());
		panelCant.add(cantPor);
		
		panel.add(titulo);
		panel.add(panelVolumen);
		panel.add(panelCant);
		
		panelContenido.add(panel);
	}
	
///Tiempo entrenamientos
	private void TiempoEntrenamiento() {
		JPanel panel = new JPanel();
		panel.setLayout(new GridLayout(5,1,5,10));
		panel.setBorder(new EmptyBorder(10,10,10,10));
		panel.setBackground(Colores.NEGRO_CARBON.getColor());
		//Titulo
		JPanel panelTitulo = new JPanel();
		panelTitulo.setBackground(Colores.NEGRO_CARBON.getColor());
		JLabel titulo = new JLabel("TIEMPOS DE ENTRENAMIENTOS");
		titulo.setHorizontalAlignment(SwingConstants.CENTER);
		titulo.setVerticalAlignment(SwingConstants.CENTER);
		titulo.setFont(new Font("Arial", Font.BOLD, 20));
		titulo.setForeground(Colores.BLANCO_CALIDO.getColor());
		
		ImageIcon icono = new ImageIcon("resources/icono_tiempo_entrenas.png");
		ImageIcon iconoBlanco = convertirIconoBlanco(icono);
		Image imagen = iconoBlanco.getImage().getScaledInstance(30, 30, Image.SCALE_SMOOTH);
		titulo.setIcon(new ImageIcon(imagen));
		titulo.setHorizontalTextPosition(SwingConstants.LEFT);
		titulo.setIconTextGap(12);
		
		panelTitulo.add(titulo);
		panelTitulo.setPreferredSize(new Dimension(600,40));
		panelContenido.add(panelTitulo, BorderLayout.NORTH);
		
		//1 Calendario
		String[] dias = {"L", "M", "X", "J", "V", "S", "D"};
		Object[][] datos = {
				{"1 - 1h 30min", "2 - 0h", "3 - 1h 15min", "4 - 0h", "5 - 1h", "6 - 0h", "7 - 0h"},
			    {"8 - 1h", "9 - 0h", "10 - 1h 20min", "11 - 0h", "12 - 1h 30min", "13 - 0h", "14 - 0h"},
			    {"15 - 1h", "16 - 0h", "17 - 1h", "18 - 0h", "19 - 1h 30min", "20 - 0h", "21 - 0h"},
			    {"22 - 1h", "23 - 0h", "24 - 1h", "25 - 0h", "26 - 1h", "27 - 0h", "28 - 0h"},
		};
		
		JTable tabla = new JTable(datos, dias);

		tabla.setRowHeight(40);
		tabla.setFillsViewportHeight(true);

		tabla.setBackground(Colores.NEGRO_CARBON.getColor());
		tabla.setForeground(Colores.DORADO.getColor());
		tabla.setFont(new Font("Arial", Font.BOLD, 14));

		tabla.setSelectionBackground(Colores.DORADO.getColor());
		tabla.setSelectionForeground(Colores.NEGRO_CARBON.getColor());
		
		tabla.setGridColor(Colores.DORADO.getColor());
		tabla.setShowGrid(true);
		tabla.setIntercellSpacing(new Dimension(1, 1));
		
		JTableHeader cabecera = tabla.getTableHeader();

	    cabecera.setBackground(Colores.NEGRO_CARBON.getColor());
	    cabecera.setForeground(Colores.BLANCO_CALIDO.getColor());
	    cabecera.setFont(new Font("Arial", Font.BOLD, 16));

	    cabecera.setBorder(
	        BorderFactory.createLineBorder(
	            Colores.DORADO.getColor(), 1
	        )
	    );
	    
	    DefaultTableCellRenderer renderer = new DefaultTableCellRenderer() {

	        @Override
	        public Component getTableCellRendererComponent(
	                JTable table,
	                Object value,
	                boolean isSelected,
	                boolean hasFocus,
	                int row,
	                int column) {

	            super.getTableCellRendererComponent(
	                table, value, isSelected, hasFocus, row, column
	            );

	            String contenido = value.toString();

	            String[] partes = contenido.split(" - ", 2);

	            if (partes.length == 2) {

	                setText(
	                    "<html><center>" +
	                    "<font color='#F5E9D5'>" + partes[0] + "</font>" +
	                    "<br>" +
	                    "<font color='#D4AF70'>" + partes[1] + "</font>" +
	                    "</center></html>"
	                );
	            }

	            setHorizontalAlignment(SwingConstants.CENTER);
	            setVerticalAlignment(SwingConstants.CENTER);

	            setBackground(Colores.NEGRO_CARBON.getColor());

	            setBorder(
	                BorderFactory.createEmptyBorder(2, 2, 2, 2)
	            );

	            return this;
	        }
	    };
	    
	    for (int i = 0; i < tabla.getColumnCount(); i++) {
	        tabla.getColumnModel().getColumn(i).setCellRenderer(renderer);
	    }
	    
	    JScrollPane scrollTabla = new JScrollPane(tabla);

	    // Borde exterior dorado con título
	    TitledBorder bordeCalendario = BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Colores.DORADO.getColor(), 2),"Calendario de entrenamiento");

	    bordeCalendario.setTitleColor(Colores.BLANCO_CALIDO.getColor());
	    bordeCalendario.setTitleFont(new Font("Arial", Font.BOLD, 14));

	    scrollTabla.setBorder(bordeCalendario);

	    // Fondo negro del JScrollPane y de su contenido
		scrollTabla.setBackground(Colores.NEGRO_CARBON.getColor());
		scrollTabla.setOpaque(true);
	
		scrollTabla.getViewport().setBackground(Colores.NEGRO_CARBON.getColor());
		scrollTabla.getViewport().setOpaque(true);
	
		// Eliminar el borde interior predeterminado
		scrollTabla.setViewportBorder(null);
	
		// Eliminar el borde predeterminado de la tabla
		tabla.setBorder(BorderFactory.createEmptyBorder());
	
		// Fondo negro de la cabecera
		cabecera.setBackground(Colores.NEGRO_CARBON.getColor());
		cabecera.setOpaque(true);
		
		//2 Horas del mes
		JPanel panelTotal = new JPanel();
		panelTotal.setLayout(new GridLayout(1,2,5,5));
		panelTotal.setBackground(Colores.NEGRO_CARBON.getColor());
		
		JLabel lblHorasMes = new JLabel("Horas totales del mes");
		TitledBorder bordeHorasMes = BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Colores.DORADO.getColor(), 2), lblHorasMes.getText());
		bordeHorasMes.setTitleColor(Colores.BLANCO_CALIDO.getColor());
		panelTotal.setBorder(bordeHorasMes);
				
		JLabel hMes = new JLabel("Horas de este mes ");
		hMes.setHorizontalAlignment(SwingConstants.LEFT);
		hMes.setVerticalAlignment(SwingConstants.CENTER);
		JLabel total = new JLabel("18 horas y 45 minutos");
		total.setFont(new Font("Arial", Font.BOLD, 25));
		hMes.setForeground(Colores.BLANCO_CALIDO.getColor());
		total.setForeground(Colores.DORADO.getColor());
		panelTotal.add(hMes);
		panelTotal.add(total);
		
		//3 Horas por semana
		JPanel panelSemanas = new JPanel();
		panelSemanas.setBackground(Colores.NEGRO_CARBON.getColor());

		JLabel lblHorasSemana = new JLabel("Horas por semana");
		TitledBorder bordeHorasSemana = BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Colores.DORADO.getColor(), 2), lblHorasSemana.getText());
		bordeHorasSemana.setTitleColor(Colores.BLANCO_CALIDO.getColor());
		panelSemanas.setBorder(bordeHorasSemana);
				
		String[] semanas = {
				"",
			    "Semana 1",
			    "Semana 2",
			    "Semana 3",
			    "Semana 4",
			};

		JComboBox<String> boxSemanas = new JComboBox<>(semanas);
		JLabel horasSemana = new JLabel("");

		horasSemana.setFont(new Font("Arial", Font.BOLD, 20));
		horasSemana.setForeground(Colores.DORADO.getColor());

		boxSemanas.addActionListener(e -> {

		    String seleccion = (String) boxSemanas.getSelectedItem();

		    if (seleccion.equals("")) {
		    	horasSemana.setText("");
		    } else if (seleccion.equals("Semana 1")) {
		        horasSemana.setText("3 horas y 45 minutos");
		    } else if (seleccion.equals("Semana 2")) {
		        horasSemana.setText("3 horas y 50 minutos");
		    } else if (seleccion.equals("Semana 3")) {
		        horasSemana.setText("3 horas y 30 minutos");
		    } else if (seleccion.equals("Semana 4")) {
		        horasSemana.setText("3 horas y 40 minutos");
		    }
		});
		
		horasSemana.setFont(new Font("Arial", Font.BOLD, 25));
		
		panelSemanas.add(boxSemanas);
		panelSemanas.add(horasSemana);
		
		//4 Media por entrena
		JPanel panelMedia = new JPanel();
		panelMedia.setLayout(new GridLayout(1,2,5,5));
		panelMedia.setBackground(Colores.NEGRO_CARBON.getColor());
		
		JLabel lblMediaEntrena = new JLabel("Media por entrenamiento");
		TitledBorder bordeMediaEntrena = BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Colores.DORADO.getColor(), 2), lblMediaEntrena.getText());
		bordeMediaEntrena.setTitleColor(Colores.BLANCO_CALIDO.getColor());
		panelMedia.setBorder(bordeMediaEntrena);
		
		JLabel media = new JLabel("1 hora y 20 minutos");
		media.setFont(new Font("Arial", Font.BOLD, 25));
		media.setForeground(Colores.DORADO.getColor());
		
		JLabel texto = new JLabel("Tiempo medio por entrenamiento");
		texto.setHorizontalAlignment(SwingConstants.LEFT);
		texto.setVerticalAlignment(SwingConstants.CENTER);
		texto.setForeground(Colores.BLANCO_CALIDO.getColor());

		panelMedia.add(texto);
		panelMedia.add(media);
		
		//5 Media descanso
		JPanel panelDescanso = new JPanel();
		panelDescanso.setLayout(new GridLayout(1,2,5,5));
		panelDescanso.setBackground(Colores.NEGRO_CARBON.getColor());
		
		JLabel lblMediaDescanso = new JLabel("Media de descanso");
		TitledBorder bordeMediaDescanso = BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Colores.DORADO.getColor(), 2), lblMediaDescanso.getText());
		bordeMediaDescanso.setTitleColor(Colores.BLANCO_CALIDO.getColor());
		panelDescanso.setBorder(bordeMediaDescanso);
		
		JLabel descanso = new JLabel("2 minutos y 40 seg");
		descanso.setFont(new Font("Arial", Font.BOLD, 25));
		JLabel descs = new JLabel("Media de los descansos ");
		descs.setHorizontalAlignment(SwingConstants.LEFT);
		descs.setVerticalAlignment(SwingConstants.CENTER);
		descanso.setForeground(Colores.DORADO.getColor());
		descs.setForeground(Colores.BLANCO_CALIDO.getColor());
		
		panelDescanso.add(descs);
		panelDescanso.add(descanso);
		
		//
		panel.add(scrollTabla);
		panel.add(panelTotal);
		panel.add(panelSemanas);
		panel.add(panelMedia);
		panel.add(panelDescanso);

		// SCROLLPANE PRINCIPAL

		JScrollPane scroll = new JScrollPane(panel);
		
		scroll.setVerticalScrollBarPolicy(
		    JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED
		);

		scroll.setHorizontalScrollBarPolicy(
		    JScrollPane.HORIZONTAL_SCROLLBAR_NEVER
		);

		panelContenido.add(scroll, BorderLayout.CENTER);
	}
	
///Series y reps
	private void SeriesReps() {
		JPanel panel = new JPanel();
		panel.setLayout(new GridLayout(3, 1));
		panel.setBackground(Colores.NEGRO_CARBON.getColor());

		//1
		JLabel titulo = new JLabel("SERIES Y REPETICIONES");
		titulo.setFont(new Font("Arial", Font.BOLD, 20));
		titulo.setHorizontalAlignment(SwingConstants.CENTER);
		titulo.setVerticalAlignment(SwingConstants.CENTER);
		titulo.setForeground(Colores.BLANCO_CALIDO.getColor());
		
		ImageIcon icono = new ImageIcon("resources/icono_series_reps.png");
		ImageIcon iconoBlanco = convertirIconoBlanco(icono);
		Image imagen = iconoBlanco.getImage().getScaledInstance(30, 30, Image.SCALE_SMOOTH);
		titulo.setIcon(new ImageIcon(imagen));
		titulo.setHorizontalTextPosition(SwingConstants.LEFT);
		titulo.setIconTextGap(12);
		
		//2
		JPanel panelSeries = new JPanel();
		panelSeries.setLayout(new GridLayout(1,2));
		panelSeries.setBackground(Colores.NEGRO_CARBON.getColor());
		
		JLabel lblSeries = new JLabel("Series");
		TitledBorder bordeSeries = BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Colores.DORADO.getColor(), 2), lblSeries.getText());
		bordeSeries.setTitleColor(Colores.BLANCO_CALIDO.getColor());
		panelSeries.setBorder(bordeSeries);
		
		JLabel series = new JLabel("Series realizadas: ");
		series.setHorizontalAlignment(SwingConstants.LEFT);
		series.setForeground(Colores.BLANCO_CALIDO.getColor());
		JLabel cantSeries = new JLabel("45");
		cantSeries.setFont(new Font("Arial", Font.BOLD, 25));
		cantSeries.setForeground(Colores.DORADO.getColor());
		panelSeries.add(series);
		panelSeries.add(cantSeries);

		//3
		JPanel panelReps = new JPanel();
		panelReps.setLayout(new GridLayout(1,2));
		panelReps.setBackground(Colores.NEGRO_CARBON.getColor());
		
		JLabel lblReps = new JLabel("Repeticiones");
		TitledBorder bordeReps = BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Colores.DORADO.getColor(), 2), lblReps.getText());
		bordeReps.setTitleColor(Colores.BLANCO_CALIDO.getColor());
		panelReps.setBorder(bordeReps);
		
		JLabel reps = new JLabel("Repeticiones realizadas: ");
		reps.setHorizontalAlignment(SwingConstants.LEFT);
		reps.setForeground(Colores.BLANCO_CALIDO.getColor());
		JLabel repsCant = new JLabel("320");
		repsCant.setFont(new Font("Arial", Font.BOLD, 25));
		repsCant.setForeground(Colores.DORADO.getColor());
		panelReps.add(reps);
		panelReps.add(repsCant);
				 
		panel.add(titulo);
		panel.add(panelSeries);
		panel.add(panelReps);

		panelContenido.add(panel, BorderLayout.CENTER);
	}
	
///Pesos
	private void Pesos() {
		JPanel panel = new JPanel();
		panel.setLayout(new BorderLayout());
		panel.setBackground(Colores.NEGRO_CARBON.getColor());
		panel.setOpaque(true);
		
		JLabel titulo = new JLabel("PESOS");
		titulo.setHorizontalAlignment(SwingConstants.CENTER);
		titulo.setVerticalAlignment(SwingConstants.CENTER);
		titulo.setFont(new Font("Arial", Font.BOLD, 20));
		titulo.setForeground(Colores.BLANCO_CALIDO.getColor());
		panel.add(titulo, BorderLayout.NORTH);
		
		ImageIcon icono = new ImageIcon("resources/icono_pesos.png");
		ImageIcon iconoBlanco = convertirIconoBlanco(icono);
		Image imagen = iconoBlanco.getImage().getScaledInstance(30, 30, Image.SCALE_SMOOTH);
		titulo.setIcon(new ImageIcon(imagen));
		titulo.setHorizontalTextPosition(SwingConstants.LEFT);
		titulo.setIconTextGap(12);
		
		JPanel panelBox = new JPanel();
		panelBox.setLayout(new BorderLayout());
		panelBox.setBackground(Colores.NEGRO_CARBON.getColor());
		panelBox.setOpaque(true);
		panel.add(panelBox, BorderLayout.CENTER);
		

		String[] partes = {
				"",
				"Pecho",
				"Espalda",
				"Piernas",
				"Brazos"
		};
		JComboBox<String> box = new JComboBox<>(partes);
		box.setPreferredSize(new Dimension(150,30));
//		box.setBackground(Colores.NEGRO_CARBON.getColor());
//	    box.setForeground(Colores.BLANCO_CALIDO.getColor());
	    box.setFont(new Font("Arial", Font.BOLD, 14));
		panelBox.add(box, BorderLayout.NORTH);
		
		String[] ejpecho = {
				"Press Banca", 
				"Press con mancuernas",
				"Fondos",
				"Apertural polea",
		};
		
		String[] ejespalda = {
				"Peso muerto",
				"Remo con barra",
				"Dominadas",
				"Jalón al pecho",
		};
		
		String[] ejpiernas = {
				"Sentadilla",
				"Prensa",
				"Máquina isquio",
				"Máquina gemelos",
		};
		
		String[] ejbrazos = {
				"Curl de bíceps",
				"Tríceps en polea",
				"Bíceps con barra",
				"Tríceps unilateral",
		};
		
		int[] pesosPecho = {60, 22, 10, 15};

		int[] pesosEspalda = {100, 50, 8, 45};

		int[] pesosPiernas = {80, 120, 40, 35};

		int[] pesosBrazos = {15, 25, 20, 12};
		
		DefaultTableModel modelo = new DefaultTableModel(
				new Object[] {"Ejercicio", "Peso (kg)"}, 0
		) {
			public boolean isCellEditable(int row, int column) {
				return column == 1;
			}
		};
		
		JTable tabla = new JTable(modelo);
		tabla.setRowHeight(40);
	    tabla.setBackground(Colores.NEGRO_CARBON.getColor());
	    tabla.setForeground(Colores.BLANCO_CALIDO.getColor());
	    tabla.setFont(new Font("Arial", Font.BOLD, 14));
	    
	    tabla.setSelectionBackground(Colores.DORADO.getColor());
	    tabla.setSelectionForeground(Colores.NEGRO_CARBON.getColor());
	    
	    tabla.setGridColor(Colores.BLANCO_CALIDO.getColor());
	    tabla.setShowGrid(true);
	    tabla.setIntercellSpacing(new Dimension(1, 1));
	    tabla.setBorder(BorderFactory.createLineBorder(Colores.BLANCO_CALIDO.getColor(), 1));
	    
	    JTableHeader cabecera = tabla.getTableHeader();
	    cabecera.setBackground(Colores.NEGRO_CARBON.getColor());
	    cabecera.setForeground(Colores.BLANCO_CALIDO.getColor());
	    cabecera.setFont(new Font("Arial", Font.BOLD, 15));
	    cabecera.setBorder(BorderFactory.createLineBorder(Colores.BLANCO_CALIDO.getColor(), 1));
	    cabecera.setOpaque(true);
	    
	    DefaultTableCellRenderer rendererEjercicios = new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(
                    JTable table, Object value,
                    boolean isSelected, boolean hasFocus,
                    int row, int column) {

                super.getTableCellRendererComponent(
                    table, value, isSelected, hasFocus, row, column
                );

                setForeground(Colores.BLANCO_CALIDO.getColor());
                setBackground(Colores.NEGRO_CARBON.getColor());
                setFont(new Font("Arial", Font.BOLD, 14));
                setHorizontalAlignment(SwingConstants.CENTER);

                if (isSelected) {
                    setBackground(Colores.DORADO.getColor());
                    setForeground(Colores.NEGRO_CARBON.getColor());
                }

                return this;
            }
        };
        
        DefaultTableCellRenderer rendererPesos = new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(
                    JTable table, Object value,
                    boolean isSelected, boolean hasFocus,
                    int row, int column) {

                super.getTableCellRendererComponent(
                    table, value, isSelected, hasFocus, row, column
                );

                setForeground(Colores.DORADO.getColor());
                setBackground(Colores.NEGRO_CARBON.getColor());
                setFont(new Font("Arial", Font.BOLD, 17));
                setHorizontalAlignment(SwingConstants.CENTER);

                if (isSelected) {
                    setBackground(Colores.DORADO.getColor());
                    setForeground(Colores.NEGRO_CARBON.getColor());
                }

                return this;
            }
        };
        
        tabla.getColumnModel().getColumn(0).setCellRenderer(rendererEjercicios);

        tabla.getColumnModel().getColumn(1).setCellRenderer(rendererPesos);
		
		JScrollPane scrollTabla = new JScrollPane(tabla);
		scrollTabla.setBackground(Colores.NEGRO_CARBON.getColor());
	    scrollTabla.getViewport().setBackground(Colores.NEGRO_CARBON.getColor());
	    scrollTabla.setBorder(BorderFactory.createLineBorder(Colores.BLANCO_CALIDO.getColor(), 1));
		panelBox.add(scrollTabla, BorderLayout.CENTER);


		box.addActionListener(e -> {
			String seleccionado = (String) box.getSelectedItem();
			
			modelo.setRowCount(0);
			
			String[] ejercicios = null;
			int[] pesos = null;
			
			if(seleccionado.equals("Pecho")) {
				ejercicios=ejpecho;
				pesos=pesosPecho;
			} else if (seleccionado.equals("Espalda")) {
				ejercicios=ejespalda;
				pesos=pesosEspalda;
			} else if (seleccionado.equals("Piernas")) {
				ejercicios=ejpiernas;
				pesos=pesosPiernas;
			} else if (seleccionado.equals("Brazos")) {
				ejercicios=ejbrazos;
				pesos=pesosBrazos;
			}
			
			if(ejercicios != null) {
				for(int i = 0; i < ejercicios.length; i++) {
					modelo.addRow(new Object[] {ejercicios[i], pesos[i]});
				}
			}
		});
		
		panelContenido.add(panel);
	}
	
///Records
	private void Records() {
		JPanel panel = new JPanel(new GridLayout(4, 1));
		panel.setBackground(Colores.NEGRO_CARBON.getColor());

		JLabel titulo = new JLabel("RÉCORDS PERSONALES");
		titulo.setFont(new Font("Arial", Font.BOLD, 20));
		titulo.setForeground(Colores.BLANCO_CALIDO.getColor());
		titulo.setVerticalAlignment(SwingConstants.CENTER);
		titulo.setHorizontalAlignment(SwingConstants.CENTER);
		panel.add(titulo);
		
		ImageIcon icono = new ImageIcon("resources/icono_records.png");
		ImageIcon iconoBlanco = convertirIconoBlanco(icono);
		Image imagen = iconoBlanco.getImage().getScaledInstance(30, 30, Image.SCALE_SMOOTH);
		titulo.setIcon(new ImageIcon(imagen));
		titulo.setHorizontalTextPosition(SwingConstants.LEFT);
		titulo.setIconTextGap(12);
		
		//Press de banca
		JPanel press = new JPanel();
		press.setBackground(Colores.NEGRO_CARBON.getColor());
		JLabel lblPress = new JLabel("Press de banca");
		TitledBorder bordePress = BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Colores.DORADO.getColor(), 2), lblPress.getText());
		bordePress.setTitleColor(Colores.BLANCO_CALIDO.getColor());
		press.setBorder(bordePress);
		
		press.setLayout(new GridLayout(1,1));
		JLabel labelpress = new JLabel("80kg");
		labelpress.setFont(new Font("Arial", Font.BOLD, 25));
		labelpress.setForeground(Colores.DORADO.getColor());
		labelpress.setHorizontalAlignment(SwingConstants.CENTER);
		labelpress.setVerticalAlignment(SwingConstants.CENTER);
		press.add(labelpress);
		panel.add(press);
		
		//Peso muerto
		JPanel pesomuerto = new JPanel();
		pesomuerto.setBackground(Colores.NEGRO_CARBON.getColor());
		
		JLabel lblPM = new JLabel("Peso muerto");
		TitledBorder bordePM = BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Colores.DORADO.getColor(), 2), lblPM.getText());
		bordePM.setTitleColor(Colores.BLANCO_CALIDO.getColor());
		pesomuerto.setBorder(bordePM);
		
		pesomuerto.setLayout(new GridLayout(1,1));
		JLabel labelpesomuerto = new JLabel("120kg");
		labelpesomuerto.setFont(new Font("Arial", Font.BOLD, 25));
		labelpesomuerto.setForeground(Colores.DORADO.getColor());
		labelpesomuerto.setHorizontalAlignment(SwingConstants.CENTER);
		labelpesomuerto.setVerticalAlignment(SwingConstants.CENTER);
		pesomuerto.add(labelpesomuerto);
		panel.add(pesomuerto);
		
		//Sentadilla
		JPanel sentadilla = new JPanel();
		sentadilla.setBackground(Colores.NEGRO_CARBON.getColor());
		
		JLabel lblSentadilla = new JLabel("Sentadilla");
		TitledBorder bordeSentadilla = BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Colores.DORADO.getColor(), 2), lblSentadilla.getText());
		bordeSentadilla.setTitleColor(Colores.BLANCO_CALIDO.getColor());
		sentadilla.setBorder(bordeSentadilla);
		sentadilla.setLayout(new GridLayout(1,1));
		JLabel labelsentadilla = new JLabel("90kg");
		labelsentadilla.setFont(new Font("Arial", Font.BOLD, 25));
		labelsentadilla.setForeground(Colores.DORADO.getColor());
		labelsentadilla.setHorizontalAlignment(SwingConstants.CENTER);
		labelsentadilla.setVerticalAlignment(SwingConstants.CENTER);
		sentadilla.add(labelsentadilla);
		panel.add(sentadilla);
	
		panelContenido.add(panel, BorderLayout.CENTER);
	}
	
///Progreso por músculo
	private void ProgresoMusculo() {
		JPanel panel = new JPanel();
		panel.setBackground(Colores.NEGRO_CARBON.getColor());
		panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

	    JLabel titulo = new JLabel("PROGRESO POR MÚSCULO");
	    titulo.setFont(new Font("Arial", Font.BOLD, 20));
	    titulo.setForeground(Colores.BLANCO_CALIDO.getColor());
	    titulo.setAlignmentX(Component.CENTER_ALIGNMENT); //Esto lo he hecho con la IA
	    titulo.setHorizontalAlignment(SwingConstants.CENTER);
	    titulo.setVerticalAlignment(SwingConstants.CENTER);
	    panel.add(titulo);
	    
		ImageIcon icono = new ImageIcon("resources/icono_progreso_musculo.png");
		ImageIcon iconoBlanco = convertirIconoBlanco(icono);
		Image imagen = iconoBlanco.getImage().getScaledInstance(30, 30, Image.SCALE_SMOOTH);
		titulo.setIcon(new ImageIcon(imagen));
		titulo.setHorizontalTextPosition(SwingConstants.LEFT);
		titulo.setIconTextGap(12);
	    
	    JPanel panelDatos = new JPanel();
	    panelDatos.setLayout(new GridLayout(2,2));
	    panel.add(panelDatos);
	    
	    //1,1
	    JPanel datosPecho = new JPanel();
	    datosPecho.setLayout(new GridLayout(1,2));
	    datosPecho.setBackground(Colores.NEGRO_CARBON.getColor());
	    
	    JLabel lblPecho = new JLabel("Pecho");
	    TitledBorder bordePecho = BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Colores.DORADO.getColor(), 2), lblPecho.getText());
		bordePecho.setTitleColor(Colores.BLANCO_CALIDO.getColor());
		datosPecho.setBorder(bordePecho);
		
	    JLabel pesoPecho = new JLabel("+8kg");
	    JLabel porPecho = new JLabel("+4,25%");
	    pesoPecho.setFont(new Font("Arial", Font.BOLD, 25));
	    porPecho.setFont(new Font("Arial", Font.BOLD, 25));
	    pesoPecho.setForeground(Colores.DORADO.getColor());
	    porPecho.setForeground(Colores.DORADO.getColor());
	    pesoPecho.setHorizontalAlignment(SwingConstants.CENTER);
	    pesoPecho.setVerticalAlignment(SwingConstants.CENTER);
	    porPecho.setHorizontalAlignment(SwingConstants.CENTER);
	    porPecho.setVerticalAlignment(SwingConstants.CENTER);
	    datosPecho.add(pesoPecho);
	    datosPecho.add(porPecho);
	    panelDatos.add(datosPecho);
	    
	    //1,2
	    JPanel datosEspalda = new JPanel();
	    datosEspalda.setLayout(new GridLayout(1,2));
	    datosEspalda.setBackground(Colores.NEGRO_CARBON.getColor());
	    
	    JLabel lblEspalda = new JLabel("Espalda");
	    TitledBorder bordeEspalda = BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Colores.DORADO.getColor(), 2), lblEspalda.getText());
		bordeEspalda.setTitleColor(Colores.BLANCO_CALIDO.getColor());
		datosEspalda.setBorder(bordeEspalda);
		
	    JLabel pesoEspalda = new JLabel("+10kg");
	    JLabel porEspalda = new JLabel("+5,1%");
	    pesoEspalda.setFont(new Font("Arial", Font.BOLD, 25));
	    porEspalda.setFont(new Font("Arial", Font.BOLD, 25));
	    pesoEspalda.setForeground(Colores.DORADO.getColor());
	    porEspalda.setForeground(Colores.DORADO.getColor());
	    pesoEspalda.setHorizontalAlignment(SwingConstants.CENTER);
	    pesoEspalda.setVerticalAlignment(SwingConstants.CENTER);
	    porEspalda.setHorizontalAlignment(SwingConstants.CENTER);
	    porEspalda.setVerticalAlignment(SwingConstants.CENTER);
	    datosEspalda.add(pesoEspalda);
	    datosEspalda.add(porEspalda);
	    panelDatos.add(datosEspalda);
	    
	    //2,1
	    JPanel datosPiernas = new JPanel();
	    datosPiernas.setLayout(new GridLayout(1,2));
	    datosPiernas.setBackground(Colores.NEGRO_CARBON.getColor());
	    
	    JLabel lblPiernas = new JLabel("Piernas");
	    TitledBorder bordePiernas = BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Colores.DORADO.getColor(), 2), lblPiernas.getText());
		bordePiernas.setTitleColor(Colores.BLANCO_CALIDO.getColor());
		datosPiernas.setBorder(bordePiernas);
		
	    JLabel pesoPiernas = new JLabel("+15kg");
	    JLabel porPiernas = new JLabel("+3,75%");
	    pesoPiernas.setFont(new Font("Arial", Font.BOLD, 25));
	    porPiernas.setFont(new Font("Arial", Font.BOLD, 25));
	    pesoPiernas.setForeground(Colores.DORADO.getColor());
	    porPiernas.setForeground(Colores.DORADO.getColor());
	    pesoPiernas.setHorizontalAlignment(SwingConstants.CENTER);
	    pesoPiernas.setVerticalAlignment(SwingConstants.CENTER);
	    porPiernas.setHorizontalAlignment(SwingConstants.CENTER);
	    porPiernas.setVerticalAlignment(SwingConstants.CENTER);
	    datosPiernas.add(pesoPiernas);
	    datosPiernas.add(porPiernas);
	    panelDatos.add(datosPiernas);
	    
	    //2,2
	    JPanel datosBrazos = new JPanel();
	    datosBrazos.setLayout(new GridLayout(1,2));
	    datosBrazos.setBackground(Colores.NEGRO_CARBON.getColor());
	    
	    JLabel lblBrazos = new JLabel("Brazos");
	    TitledBorder bordeBrazos = BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Colores.DORADO.getColor(), 2), lblBrazos.getText());
		bordeBrazos.setTitleColor(Colores.BLANCO_CALIDO.getColor());
		datosBrazos.setBorder(bordeBrazos);
		
	    JLabel pesoBrazos = new JLabel("+4kg");
	    JLabel porBrazos = new JLabel("+4,5%");
	    pesoBrazos.setFont(new Font("Arial", Font.BOLD, 25));
	    porBrazos.setFont(new Font("Arial", Font.BOLD, 25));
	    pesoBrazos.setForeground(Colores.DORADO.getColor());
	    porBrazos.setForeground(Colores.DORADO.getColor());
	    pesoBrazos.setHorizontalAlignment(SwingConstants.CENTER);
	    pesoBrazos.setVerticalAlignment(SwingConstants.CENTER);
	    porBrazos.setHorizontalAlignment(SwingConstants.CENTER);
	    porBrazos.setVerticalAlignment(SwingConstants.CENTER);
	    datosBrazos.add(pesoBrazos);
	    datosBrazos.add(porBrazos);
	    panelDatos.add(datosBrazos);

	    panelContenido.add(panel, BorderLayout.CENTER);
	}
	
	//Con IA
	private ImageIcon convertirIconoBlanco(ImageIcon icono) {

	    BufferedImage original = new BufferedImage(
	        icono.getIconWidth(),
	        icono.getIconHeight(),
	        BufferedImage.TYPE_INT_ARGB
	    );

	    Graphics2D g = original.createGraphics();
	    g.drawImage(icono.getImage(), 0, 0, null);
	    g.dispose();

	    for (int y = 0; y < original.getHeight(); y++) {
	        for (int x = 0; x < original.getWidth(); x++) {

	            int pixel = original.getRGB(x, y);
	            int alpha = (pixel >> 24) & 0xff;

	            if (alpha > 0) {
	                original.setRGB(x, y, (alpha << 24) | 0x00F5E9D5);
	            }
	        }
	    }

	    return new ImageIcon(original);
	}

}
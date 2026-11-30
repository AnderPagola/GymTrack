package gui;

import java.awt.Component;
import java.awt.Container;
import java.awt.Color;
import javax.swing.*;
import javax.swing.border.TitledBorder;
import javax.swing.table.JTableHeader;
import javax.swing.plaf.basic.BasicComboBoxRenderer;
import domain.Colores;

final class EstiloProgreso {
    private static final Color FONDO = Colores.NEGRO_CARBON.getColor();
    private static final Color PANEL = Colores.GRIS_OSCURO.getColor();
    private static final Color DORADO = Colores.DORADO.getColor();
    private static final Color TEXTO = Colores.BLANCO_CALIDO.getColor();

    private EstiloProgreso() { }

    //Recorremos los componentes de la ventana sin cambiar su distribucion
    static void aplicar(Component componente) {
        if (componente instanceof Container contenedor) {
            for (Component hijo : contenedor.getComponents()) {
                aplicar(hijo);
            }
        }
        componente.setBackground(FONDO);
        componente.setForeground(TEXTO);

        //Colores de botones, etiquetas y campos de entrada
        if (componente instanceof JButton boton) {
            boton.setBackground(boton.isEnabled() ? DORADO : PANEL);
            boton.setForeground(boton.isEnabled() ? FONDO : TEXTO);
            boton.setOpaque(true);
            boton.setContentAreaFilled(true);
        } else if (componente instanceof JTextField campo) {
            campo.setBackground(PANEL);
            campo.setCaretColor(TEXTO);
            campo.setSelectionColor(DORADO);
            campo.setSelectedTextColor(FONDO);
        } else if (componente instanceof JComboBox<?> combo) {
            combo.setBackground(PANEL);
            combo.setRenderer(new BasicComboBoxRenderer() {
                private static final long serialVersionUID = 1L;
                @Override
                public Component getListCellRendererComponent(JList<?> lista,
                        Object valor, int indice, boolean seleccionado, boolean foco) {
                    super.getListCellRendererComponent(lista, valor, indice, seleccionado, foco);
                    setBackground(seleccionado ? DORADO : PANEL);
                    setForeground(seleccionado ? FONDO : TEXTO);
                    return this;
                }
            });
        } else if (componente instanceof JTable tabla) {
            //Tabla y encabezados.
            tabla.setBackground(PANEL);
            tabla.setGridColor(Colores.GRIS_PLATA.getColor());
            tabla.setSelectionBackground(DORADO);
            tabla.setSelectionForeground(FONDO);
            JTableHeader cabecera = tabla.getTableHeader();
            cabecera.setBackground(DORADO);
            cabecera.setForeground(FONDO);
            cabecera.setOpaque(true);
        } else if (componente instanceof JTableHeader cabecera) {
            cabecera.setBackground(DORADO);
            cabecera.setForeground(FONDO);
        } else if (componente instanceof JViewport) {
            componente.setBackground(PANEL);
        }

        //Bordes y títulos de las secciones.
        if (componente instanceof JComponent jc && jc.getBorder() instanceof TitledBorder borde) {
            borde.setTitleColor(DORADO);
            borde.setBorder(BorderFactory.createLineBorder(DORADO));
            jc.setBackground(PANEL);
        }
    }
}

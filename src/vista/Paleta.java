package vista;

import javax.swing.JButton;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;

public final class Paleta {

    public static final Color FONDO = new Color(255, 247, 232);
    public static final Color PANEL = new Color(255, 233, 191);
    public static final Color MORADO = new Color(67, 43, 112);
    public static final Color LILA = new Color(113, 79, 166);
    public static final Color TURQUESA = new Color(26, 145, 137);
    public static final Color CORAL = new Color(228, 91, 84);
    public static final Color AMARILLO = new Color(255, 196, 77);
    public static final Color TEXTO = new Color(43, 35, 61);
    public static final Color BORDE = new Color(207, 190, 221);

    private Paleta() {
    }

    public static void estilizarBoton(JButton boton, Color fondo, Color texto) {
        boton.setBackground(fondo);
        boton.setForeground(texto);
        boton.setOpaque(true);
        boton.setFocusPainted(false);
        boton.setBorderPainted(false);
        boton.setFont(boton.getFont().deriveFont(Font.BOLD));
        boton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }
}

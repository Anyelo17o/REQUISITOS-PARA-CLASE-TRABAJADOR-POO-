package vista;

import modelo.Evento;
import javax.swing.*;
import java.awt.*;
import java.net.URL;

public class EventosView extends JPanel {

    public final JButton btnAnterior = new JButton("Anterior");
    public final JButton btnSiguiente = new JButton("Siguiente");

    private final CardLayout carrusel = new CardLayout();
    private final JPanel tarjetas = new JPanel(carrusel);
    private final JLabel posicion = new JLabel("", SwingConstants.CENTER);
    private final int totalEventos;

    public EventosView(Evento[] eventos) {
        super(new BorderLayout(0, 12));
        setBackground(Paleta.FONDO);
        setBorder(BorderFactory.createEmptyBorder(16, 24, 16, 24));
        totalEventos = eventos.length;

        for (int i = 0; i < totalEventos; i++) {
            tarjetas.add(crearTarjeta(eventos[i]), Integer.toString(i));
        }
        add(tarjetas, BorderLayout.CENTER);

        JPanel navegacion = new JPanel(new FlowLayout(FlowLayout.CENTER, 16, 0));
        navegacion.setBackground(Paleta.FONDO);
        Paleta.estilizarBoton(btnAnterior, Paleta.MORADO, Color.WHITE);
        Paleta.estilizarBoton(btnSiguiente, Paleta.TURQUESA, Color.WHITE);
        posicion.setForeground(Paleta.MORADO);
        posicion.setFont(posicion.getFont().deriveFont(Font.BOLD, 15f));
        navegacion.add(btnAnterior);
        navegacion.add(posicion);
        navegacion.add(btnSiguiente);
        add(navegacion, BorderLayout.SOUTH);
        mostrarEvento(0);
    }

    public int getTotalEventos() {
        return totalEventos;
    }

    public void mostrarEvento(int indice) {
        carrusel.show(tarjetas, Integer.toString(indice));
        posicion.setText((indice + 1) + " de " + totalEventos);
    }

    private JPanel crearTarjeta(Evento evento) {
        JPanel tarjeta = new JPanel(new BorderLayout(0, 10));
        tarjeta.setBackground(Color.WHITE);
        tarjeta.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Paleta.AMARILLO, 2),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)));
        JLabel nombre = new JLabel(evento.getnombre(), SwingConstants.CENTER);
        nombre.setFont(nombre.getFont().deriveFont(Font.BOLD, 22f));
        nombre.setForeground(Paleta.MORADO);
        tarjeta.add(nombre, BorderLayout.NORTH);

        JLabel afiche = new JLabel("", SwingConstants.CENTER);
        afiche.setPreferredSize(new Dimension(400, 340));
        URL recurso = getClass().getResource("/recursos/" + evento.getimagen());
        if (recurso != null) {
            ImageIcon original = new ImageIcon(recurso);
            double escala = Math.min(400.0 / original.getIconWidth(), 340.0 / original.getIconHeight());
            int ancho = (int) Math.round(original.getIconWidth() * escala);
            int alto = (int) Math.round(original.getIconHeight() * escala);
            afiche.setIcon(new ImageIcon(original.getImage().getScaledInstance(ancho, alto, Image.SCALE_SMOOTH)));
        } else {
            afiche.setText("Afiche no disponible");
        }
        afiche.getAccessibleContext().setAccessibleName("Afiche de " + evento.getnombre());
        tarjeta.add(afiche, BorderLayout.CENTER);

        JLabel detalle = new JLabel(evento.getFechaFormateada() + " · "
                + Evento.formatearPrecio(evento.getprecio()) + " por boleta", SwingConstants.CENTER);
        detalle.setForeground(Paleta.CORAL);
        detalle.setFont(detalle.getFont().deriveFont(Font.BOLD, 15f));
        tarjeta.add(detalle, BorderLayout.SOUTH);
        return tarjeta;
    }
}

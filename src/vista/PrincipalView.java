package vista;

import javax.swing.*;
import java.awt.Color;
import java.awt.Font;
import modelo.Evento;

public class PrincipalView extends JFrame {

    public final JTabbedPane pestanas = new JTabbedPane(JTabbedPane.TOP);
    public final EventosView eventos;
    public final ComprarView comprar;
    public final JPanel cerrarSesion = new JPanel();

    public PrincipalView() {
        super("CaliVentas");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        getContentPane().setBackground(Paleta.FONDO);

        Evento[] cartelera = {Evento.PACIFICO, Evento.SALSA, Evento.FERIA};
        eventos = new EventosView(cartelera);
        comprar = new ComprarView(cartelera);
        pestanas.addTab("Eventos", eventos);
        pestanas.addTab("Comprar", comprar);
        pestanas.addTab("Cerrar sesión", cerrarSesion);
        pestanas.setBackground(Paleta.MORADO);
        pestanas.setForeground(Color.WHITE);
        pestanas.setFont(pestanas.getFont().deriveFont(Font.BOLD, 14f));
        eventos.setBackground(Paleta.FONDO);
        comprar.setBackground(Paleta.FONDO);
        cerrarSesion.setBackground(Paleta.CORAL);

        setContentPane(pestanas);
        pack();
        setMinimumSize(getSize());
        setLocationRelativeTo(null);
    }
}

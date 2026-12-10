package vista;

import javax.swing.*;
import modelo.Evento;

public class PrincipalView extends JFrame {

    public final JTabbedPane pestanas = new JTabbedPane(JTabbedPane.TOP);
    public final EventosView eventos;
    public final ComprarView comprar;
    public final JPanel cerrarSesion = new JPanel();

    public PrincipalView() {
        super("CaliVentas");
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        Evento[] cartelera = {Evento.PACIFICO, Evento.SALSA, Evento.FERIA};
        eventos = new EventosView(cartelera);
        comprar = new ComprarView(cartelera);
        pestanas.addTab("Eventos", eventos);
        pestanas.addTab("Comprar", comprar);
        pestanas.addTab("Cerrar sesión", cerrarSesion);

        setContentPane(pestanas);
        pack();
        setMinimumSize(getSize());
        setLocationRelativeTo(null);
    }
}


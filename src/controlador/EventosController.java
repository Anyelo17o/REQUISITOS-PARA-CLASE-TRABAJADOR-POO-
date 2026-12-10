package controlador;

import vista.EventosView;

public class EventosController {

    private final EventosView vista;
    private int indice;

    public EventosController(EventosView vista) {
        this.vista = vista;
        vista.btnAnterior.addActionListener(e -> mover(-1));
        vista.btnSiguiente.addActionListener(e -> mover(1));
    }

    private void mover(int paso) {
        indice = Math.floorMod(indice + paso, vista.getTotalEventos());
        vista.mostrarEvento(indice);
    }
}


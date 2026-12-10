package controlador;

import vista.PrincipalView;
import vista.LoginView;
import modelo.RegistroVentas;

public class PrincipalController {

    private final PrincipalView vista;
    private final RegistroVentas registro;

    public PrincipalController(PrincipalView vista, RegistroVentas registro) {
        this.vista = vista;
        this.registro = registro;
        new EventosController(vista.eventos);
        new ComprarController(vista.comprar, registro);
        vista.pestanas.addChangeListener(e -> {
            if (vista.pestanas.getSelectedComponent() == vista.cerrarSesion) {
                cerrarSesion();
            }
        });
    }

    private void cerrarSesion() {
        LoginView login = new LoginView();
        new LoginController(login, registro);
        login.setVisible(true);
        vista.dispose();
    }
}


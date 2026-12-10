// PROGRAMAR LAS ACCIONES O LOS EVENTOS
package controlador;

import javax.swing.JOptionPane;
import modelo.RegistroVentas;
import vista.LoginView;
import vista.PrincipalView;

public class LoginController {

    private final LoginView vista;
    private final RegistroVentas registro;

    public LoginController(LoginView vista, RegistroVentas registro) {
        this.vista = vista;
        this.registro = registro;
        vista.btnIngresar.addActionListener(e -> validar());
    }

    private void validar() {
        String usuario = vista.txtUsuario.getText();
        String clave = new String(vista.txtClave.getPassword());

        if (usuario.equals("Operario") && clave.equals("Caliventas")) {
            PrincipalView principal = new PrincipalView();
            new PrincipalController(principal, registro);
            principal.setVisible(true);
            vista.dispose();
        } else {
            JOptionPane.showMessageDialog(vista, "DATOS INCORRECTOS");
        }
    }
}


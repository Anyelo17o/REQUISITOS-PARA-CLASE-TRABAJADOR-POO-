import vista.LoginView;
import controlador.LoginController;
import modelo.RegistroVentas;

public class Main {

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> {
            RegistroVentas registro = new RegistroVentas();
            LoginView login = new LoginView();
            new LoginController(login, registro);
            login.setVisible(true);
        });
    }
}


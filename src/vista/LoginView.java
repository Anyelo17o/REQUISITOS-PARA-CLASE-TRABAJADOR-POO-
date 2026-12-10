package vista;

import javax.swing.*;
import java.awt.Color;

public class LoginView extends VentanaView {

    public JTextField txtUsuario;
    public JPasswordField txtClave;
    public JButton btnIngresar;

    public LoginView() {
        super("CaliVentas - Ingresar");

        // CREAR LAS CELDAS DE USUARIO Y CONTRASEÑA
        JLabel lblUsuario = new JLabel("Usuario:");
        lblUsuario.setFont(fuente(INGRESO, 24));
        lblUsuario.setForeground(Paleta.TEXTO);
        colocar(lblUsuario, 20, 222, 155, 52);
        txtUsuario = new JTextField();
        prepararCampo(txtUsuario, 222);
        lblUsuario.setLabelFor(txtUsuario);

        JLabel lblClave = new JLabel("Contraseña:");
        lblClave.setFont(fuente(INGRESO, 24));
        lblClave.setForeground(Paleta.TEXTO);
        colocar(lblClave, 20, 350, 160, 52);
        txtClave = new JPasswordField();
        prepararCampo(txtClave, 350);
        lblClave.setLabelFor(txtClave);

        btnIngresar = crearBoton("INGRESAR", Paleta.TURQUESA, Color.WHITE, INGRESO, 124, 487, 226, 64);
        getRootPane().setDefaultButton(btnIngresar);
    }

    private void prepararCampo(JTextField campo, int y) {
        campo.setBackground(Color.WHITE);
        campo.setForeground(Paleta.TEXTO);
        campo.setCaretColor(Paleta.MORADO);
        campo.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Paleta.BORDE, 1),
                BorderFactory.createEmptyBorder(0, 8, 0, 8)));
        campo.setFont(fuente(INGRESO, 21));
        colocar(campo, 182, y, 212, 52);
    }
}

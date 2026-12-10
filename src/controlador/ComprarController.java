package controlador;

import java.text.Normalizer;
import java.util.regex.Pattern;
import javax.swing.JComponent;
import javax.swing.JOptionPane;
import modelo.Evento;
import modelo.RegistroVentas;
import modelo.RegistroVentas.CupoInsuficienteException;
import vista.ComprarView;

public class ComprarController {

    private static final Pattern SOLO_LETRAS = Pattern.compile("\\p{L}+");
    private static final Pattern CEDULA_VALIDA = Pattern.compile("[0-9]{5,10}");

    private final ComprarView vista;
    private final RegistroVentas registro;

    public ComprarController(ComprarView vista, RegistroVentas registro) {
        this.vista = vista;
        this.registro = registro;
        vista.btnRegistrar.addActionListener(e -> registrarDatos());
        vista.btnEditar.addActionListener(e -> editarDatos());
        vista.rbDebito.addActionListener(e -> vista.btnConfirmar.setEnabled(true));
        vista.rbCredito.addActionListener(e -> vista.btnConfirmar.setEnabled(true));
        vista.btnConfirmar.addActionListener(e -> confirmarCompra());
        vista.btnHistorial.addActionListener(e -> vista.mostrarHistorial(registro.historial()));
    }

    private void registrarDatos() {
        String nombre = normalizarNombre(vista.txtNombre.getText());
        String apellido = normalizarNombre(vista.txtApellido.getText());
        String cedula = cedulaRegistrada();
        Evento evento = (Evento) vista.cmbEvento.getSelectedItem();
        if (!SOLO_LETRAS.matcher(nombre).matches()) {
            avisarCampo(vista.txtNombre, "Escribe el primer nombre usando solo letras.");
            return;
        }
        if (!SOLO_LETRAS.matcher(apellido).matches()) {
            avisarCampo(vista.txtApellido, "Escribe el primer apellido usando solo letras.");
            return;
        }
        if (!CEDULA_VALIDA.matcher(cedula).matches()) {
            avisarCampo(vista.txtCedula,
                    "La cédula debe tener entre 5 y 10 dígitos, sin letras, espacios ni símbolos.");
            return;
        }
        if (evento == null) {
            avisarCampo(vista.cmbEvento, "Selecciona un evento.");
            return;
        }

        int cantidad = cantidadSeleccionada();
        int disponibles = registro.disponibles(cedula);
        if (cantidad > disponibles) {
            avisarCupo(disponibles);
            return;
        }
        vista.resumen.setText("Datos registrados\n\n" + detalleCompra(cedula, evento, cantidad)
                + "\n\nSelecciona el medio de pago.");
        vista.resumen.setCaretPosition(0);
        vista.habilitarPago(true);
        vista.rbDebito.requestFocusInWindow();
    }

    private void confirmarCompra() {
        String cedula = cedulaRegistrada();
        Evento evento = (Evento) vista.cmbEvento.getSelectedItem();
        int cantidad = cantidadSeleccionada();
        String medioPago = vista.rbDebito.isSelected() ? vista.rbDebito.getText() : vista.rbCredito.getText();
        String detalle = detalleCompra(cedula, evento, cantidad) + "\nMedio de pago: " + medioPago;

        try {
            registro.registrar(cedula, cantidad, detalle);
        } catch (CupoInsuficienteException error) {
            editarDatos();
            avisarCupo(error.getDisponibles());
            return;
        }

        vista.resumen.setText("Compra registrada\n\n" + detalle);
        vista.resumen.setCaretPosition(0);
        vista.habilitarPago(false);
        vista.txtNombre.setText("");
        vista.txtApellido.setText("");
        vista.txtCedula.setText("");
        vista.cmbEvento.setSelectedIndex(-1);
        vista.cmbCantidad.setSelectedIndex(0);
        vista.txtNombre.requestFocusInWindow();
    }

    private void editarDatos() {
        vista.habilitarPago(false);
        vista.resumen.setText("");
        vista.txtNombre.requestFocusInWindow();
    }

    private String cedulaRegistrada() {
        return vista.txtCedula.getText();
    }

    private String normalizarNombre(String texto) {
        return Normalizer.normalize(texto, Normalizer.Form.NFC);
    }

    private int cantidadSeleccionada() {
        return (Integer) vista.cmbCantidad.getSelectedItem();
    }

    private String detalleCompra(String cedula, Evento evento, int cantidad) {
        return "Primer nombre: " + normalizarNombre(vista.txtNombre.getText())
                + "\nPrimer apellido: " + normalizarNombre(vista.txtApellido.getText())
                + "\nCédula: " + cedula
                + "\nEvento: " + evento.getnombre()
                + "\nFecha del evento: " + evento.getFechaFormateada()
                + "\nBoletas: " + cantidad
                + "\nTotal: " + Evento.formatearPrecio(evento.getprecio() * cantidad);
    }

    private void avisarCupo(int disponibles) {
        avisar("El límite es de " + RegistroVentas.LIMITE_POR_CEDULA + " boletas por cédula. "
                + "Boletas disponibles para esta cédula: " + disponibles + ".");
    }

    private void avisar(String mensaje) {
        JOptionPane.showMessageDialog(vista, mensaje);
    }

    private void avisarCampo(JComponent campo, String mensaje) {
        avisar(mensaje);
        campo.requestFocusInWindow();
    }
}

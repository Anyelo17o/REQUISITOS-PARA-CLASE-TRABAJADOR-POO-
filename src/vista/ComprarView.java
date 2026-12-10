package vista;

import javax.swing.*;
import java.awt.*;
import modelo.Evento;
import modelo.RegistroVentas;

public class ComprarView extends JPanel {

    public final JTextField txtNombre = new JTextField(18);
    public final JTextField txtApellido = new JTextField(18);
    public final JTextField txtCedula = new JTextField(18);
    public final JComboBox<Evento> cmbEvento;
    public final JComboBox<Integer> cmbCantidad = new JComboBox<>();
    public final JButton btnRegistrar = new JButton("Registrar datos");
    public final JButton btnEditar = new JButton("Editar datos");
    public final JRadioButton rbDebito = new JRadioButton("Tarjeta débito");
    public final JRadioButton rbCredito = new JRadioButton("Tarjeta de crédito");
    public final ButtonGroup metodosPago = new ButtonGroup();
    public final JButton btnConfirmar = new JButton("Confirmar compra");
    public final JButton btnHistorial = new JButton("Ver historial");
    public final JTextArea resumen = new JTextArea(12, 25);

    public ComprarView(Evento[] eventos) {
        super(new BorderLayout(16, 12));
        setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));

        cmbEvento = new JComboBox<>(eventos);
        cmbEvento.setSelectedIndex(-1);
        for (int cantidad = 1; cantidad <= RegistroVentas.LIMITE_POR_CEDULA; cantidad++) {
            cmbCantidad.addItem(cantidad);
        }
        JPanel formulario = new JPanel(new GridBagLayout());
        formulario.setBorder(BorderFactory.createTitledBorder("Datos del cliente"));
        agregarCampo(formulario, "Primer nombre", txtNombre, 0);
        agregarCampo(formulario, "Primer apellido", txtApellido, 1);
        agregarCampo(formulario, "Cédula", txtCedula, 2);
        agregarCampo(formulario, "Evento", cmbEvento, 3);
        agregarCampo(formulario, "Cantidad de boletas", cmbCantidad, 4);

        JPanel acciones = new JPanel(new FlowLayout(FlowLayout.LEADING));
        acciones.add(btnRegistrar);
        acciones.add(btnEditar);

        JPanel datos = new JPanel(new BorderLayout());
        datos.add(formulario, BorderLayout.CENTER);
        datos.add(acciones, BorderLayout.SOUTH);
        JPanel captura = new JPanel(new BorderLayout());
        captura.add(datos, BorderLayout.NORTH);
        add(captura, BorderLayout.WEST);

        metodosPago.add(rbDebito);
        metodosPago.add(rbCredito);
        JPanel pago = new JPanel(new FlowLayout(FlowLayout.LEADING));
        pago.setBorder(BorderFactory.createTitledBorder("Medio de pago"));
        pago.add(rbDebito);
        pago.add(rbCredito);
        pago.add(btnConfirmar);
        add(pago, BorderLayout.SOUTH);

        resumen.setEditable(false);
        resumen.setLineWrap(true);
        resumen.setWrapStyleWord(true);
        resumen.setMargin(new Insets(8, 8, 8, 8));
        resumen.getAccessibleContext().setAccessibleName("Resumen de la compra");
        JScrollPane contenedorResumen = new JScrollPane(resumen);
        contenedorResumen.setBorder(BorderFactory.createTitledBorder("Resumen de la compra"));
        JPanel accionesResumen = new JPanel(new FlowLayout(FlowLayout.TRAILING));
        accionesResumen.add(btnHistorial);
        JPanel panelResumen = new JPanel(new BorderLayout());
        panelResumen.add(contenedorResumen, BorderLayout.CENTER);
        panelResumen.add(accionesResumen, BorderLayout.SOUTH);
        add(panelResumen, BorderLayout.CENTER);
        habilitarPago(false);
    }

    public void mostrarHistorial(String compras) {
        String texto = compras.isEmpty() ? "Todavía no hay compras confirmadas." : compras;
        JTextArea historial = new JTextArea(texto, 16, 36);
        historial.setEditable(false);
        historial.setLineWrap(true);
        historial.setWrapStyleWord(true);
        historial.setCaretPosition(0);
        JOptionPane.showMessageDialog(this, new JScrollPane(historial),
                "Historial de compras", JOptionPane.PLAIN_MESSAGE);
    }

    public void habilitarPago(boolean habilitado) {
        txtNombre.setEnabled(!habilitado);
        txtApellido.setEnabled(!habilitado);
        txtCedula.setEnabled(!habilitado);
        cmbEvento.setEnabled(!habilitado);
        cmbCantidad.setEnabled(!habilitado);
        btnRegistrar.setEnabled(!habilitado);
        btnEditar.setEnabled(habilitado);
        rbDebito.setEnabled(habilitado);
        rbCredito.setEnabled(habilitado);
        metodosPago.clearSelection();
        btnConfirmar.setEnabled(false);
    }

    private void agregarCampo(JPanel formulario, String texto, JComponent campo, int fila) {
        JLabel etiqueta = new JLabel(texto);
        etiqueta.setLabelFor(campo);
        GridBagConstraints posicion = new GridBagConstraints();
        posicion.gridy = fila;
        posicion.anchor = GridBagConstraints.LINE_START;
        posicion.insets = new Insets(6, 8, 6, 8);
        formulario.add(etiqueta, posicion);

        posicion.gridx = 1;
        posicion.weightx = 1;
        posicion.fill = GridBagConstraints.HORIZONTAL;
        formulario.add(campo, posicion);
    }
}


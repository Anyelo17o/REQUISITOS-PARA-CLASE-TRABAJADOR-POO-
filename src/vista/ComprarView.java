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
        setBackground(Paleta.FONDO);
        setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));

        cmbEvento = new JComboBox<>(eventos);
        cmbEvento.setSelectedIndex(-1);
        for (int cantidad = 1; cantidad <= RegistroVentas.LIMITE_POR_CEDULA; cantidad++) {
            cmbCantidad.addItem(cantidad);
        }
        JPanel formulario = new JPanel(new GridBagLayout());
        formulario.setBackground(Paleta.PANEL);
        formulario.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(Paleta.AMARILLO, 2), "Datos del cliente"));
        agregarCampo(formulario, "Primer nombre", txtNombre, 0);
        agregarCampo(formulario, "Primer apellido", txtApellido, 1);
        agregarCampo(formulario, "Cédula", txtCedula, 2);
        agregarCampo(formulario, "Evento", cmbEvento, 3);
        agregarCampo(formulario, "Cantidad de boletas", cmbCantidad, 4);

        JPanel acciones = new JPanel(new FlowLayout(FlowLayout.LEADING));
        acciones.setBackground(Paleta.PANEL);
        Paleta.estilizarBoton(btnRegistrar, Paleta.TURQUESA, Color.WHITE);
        Paleta.estilizarBoton(btnEditar, Paleta.LILA, Color.WHITE);
        acciones.add(btnRegistrar);
        acciones.add(btnEditar);

        JPanel datos = new JPanel(new BorderLayout());
        datos.setBackground(Paleta.FONDO);
        datos.add(formulario, BorderLayout.CENTER);
        datos.add(acciones, BorderLayout.SOUTH);
        JPanel captura = new JPanel(new BorderLayout());
        captura.setBackground(Paleta.FONDO);
        captura.add(datos, BorderLayout.NORTH);
        add(captura, BorderLayout.WEST);

        metodosPago.add(rbDebito);
        metodosPago.add(rbCredito);
        JPanel pago = new JPanel(new FlowLayout(FlowLayout.LEADING));
        pago.setBackground(Paleta.MORADO);
        pago.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(Paleta.AMARILLO, 2), "Medio de pago",
                0, 0, null, Color.WHITE));
        rbDebito.setBackground(Paleta.MORADO);
        rbCredito.setBackground(Paleta.MORADO);
        rbDebito.setForeground(Color.WHITE);
        rbCredito.setForeground(Color.WHITE);
        Paleta.estilizarBoton(btnConfirmar, Paleta.CORAL, Color.WHITE);
        pago.add(rbDebito);
        pago.add(rbCredito);
        pago.add(btnConfirmar);
        add(pago, BorderLayout.SOUTH);

        resumen.setEditable(false);
        resumen.setBackground(new Color(248, 241, 255));
        resumen.setForeground(Paleta.TEXTO);
        resumen.setCaretColor(Paleta.MORADO);
        resumen.setLineWrap(true);
        resumen.setWrapStyleWord(true);
        resumen.setMargin(new Insets(8, 8, 8, 8));
        resumen.getAccessibleContext().setAccessibleName("Resumen de la compra");
        JScrollPane contenedorResumen = new JScrollPane(resumen);
        contenedorResumen.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(Paleta.LILA, 2), "Resumen de la compra"));
        JPanel accionesResumen = new JPanel(new FlowLayout(FlowLayout.TRAILING));
        accionesResumen.setBackground(Paleta.FONDO);
        Paleta.estilizarBoton(btnHistorial, Paleta.AMARILLO, Paleta.TEXTO);
        accionesResumen.add(btnHistorial);
        JPanel panelResumen = new JPanel(new BorderLayout());
        panelResumen.setBackground(Paleta.FONDO);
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
        etiqueta.setForeground(Paleta.TEXTO);
        etiqueta.setLabelFor(campo);
        GridBagConstraints posicion = new GridBagConstraints();
        posicion.gridy = fila;
        posicion.anchor = GridBagConstraints.LINE_START;
        posicion.insets = new Insets(6, 8, 6, 8);
        formulario.add(etiqueta, posicion);

        posicion.gridx = 1;
        posicion.weightx = 1;
        posicion.fill = GridBagConstraints.HORIZONTAL;
        campo.setForeground(Paleta.TEXTO);
        campo.setBackground(Color.WHITE);
        campo.setFont(campo.getFont().deriveFont(14f));
        campo.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Paleta.BORDE, 1),
                BorderFactory.createEmptyBorder(5, 7, 5, 7)));
        formulario.add(campo, posicion);
    }
}

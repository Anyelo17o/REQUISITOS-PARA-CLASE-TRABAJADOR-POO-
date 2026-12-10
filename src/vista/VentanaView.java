package vista;

import javax.swing.*;
import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import java.io.InputStream;
import java.util.Objects;

public class VentanaView extends JFrame {

    protected static final Color AZUL = new Color(91, 145, 225);
    protected static final Color ROJO = new Color(215, 94, 94);
    protected static final Color FONDO = new Color(181, 182, 181);
    protected static final Font TITULOS = cargarFuente("holtwoodonesc");
    protected static final Font INGRESO = cargarFuente("inter");
    protected static final Font SESION = cargarFuente("hindsiliguri");
    protected static final Font PAGO = cargarFuente("irishgrover");

    private final JPanel panel = new JPanel(null);
    private final double escala;

    public VentanaView(String titulo) {
        setTitle(titulo);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // AJUSTAR EL FORMATO VERTICAL A LA PANTALLA DEL COMPUTADOR
        Rectangle area = GraphicsEnvironment.getLocalGraphicsEnvironment().getMaximumWindowBounds();
        escala = Math.min(1.0, Math.min((area.width - 32) / 440.0, (area.height - 72) / 956.0));
        panel.setBackground(FONDO);
        panel.setPreferredSize(new Dimension(medida(440), medida(956)));
        JPanel centro = new JPanel(new GridBagLayout());
        centro.setBackground(FONDO);
        centro.add(panel);
        JScrollPane scroll = new JScrollPane(centro);
        scroll.setBorder(null);
        setContentPane(scroll);
        pack();
        setLocationRelativeTo(null);

        JLabel lblTitulo = new JLabel("CaliVentas", SwingConstants.CENTER);
        lblTitulo.setFont(fuente(TITULOS, 36));
        lblTitulo.setForeground(Color.BLACK);
        colocar(lblTitulo, 77, 64, 285, 58);
    }

    private static Font cargarFuente(String nombre) {
        String archivo = "/recursos/fuentes/" + nombre + "/fuente.ttf";
        try (InputStream entrada = VentanaView.class.getResourceAsStream(archivo)) {
            return Font.createFont(Font.TRUETYPE_FONT, Objects.requireNonNull(entrada, archivo));
        } catch (Exception error) {
            throw new IllegalStateException("No se pudo cargar " + archivo, error);
        }
    }

    private int medida(double valor) {
        return (int) Math.round(valor * escala);
    }

    protected Font fuente(Font familia, int tamano) {
        return familia.deriveFont((float) (tamano * escala));
    }

    protected void colocar(JComponent elemento, int x, int y, int ancho, int alto) {
        elemento.setBounds(medida(x), medida(y), medida(x + ancho) - medida(x),
                medida(y + alto) - medida(y));
        panel.add(elemento);
    }

    protected JButton crearBoton(String texto, Color fondo, Color letra, Font familia,
                                 int x, int y, int ancho, int alto) {
        JButton boton = new JButton(texto);
        boton.setFont(fuente(familia, 24));
        boton.setForeground(letra);
        boton.setBackground(fondo);
        boton.setOpaque(true);
        boton.setBorder(BorderFactory.createEmptyBorder());
        boton.setMargin(new Insets(0, 0, 0, 0));
        boton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        colocar(boton, x, y, ancho, alto);

        // EFECTO DEL BOTON AL PASAR EL MOUSE
        boton.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                boton.setBackground(fondo.darker());
            }

            public void mouseExited(MouseEvent e) {
                boton.setBackground(fondo);
            }
        });
        return boton;
    }

    // MOSTRAR EL AFICHE CON EL RECORTE DE SU MARCO EN EL PROTOTIPO
    protected JLabel colocarImagen(String archivo, String descripcion, int x, int y,
                                    int ancho, int alto, int dx, int dy, int anchoFoto, int altoFoto) {
        try (InputStream entrada = getClass().getResourceAsStream("/recursos/" + archivo)) {
            BufferedImage original = ImageIO.read(Objects.requireNonNull(entrada, archivo));
            int w = medida(x + ancho) - medida(x);
            int h = medida(y + alto) - medida(y);
            BufferedImage marco = new BufferedImage(w, h, BufferedImage.TYPE_INT_ARGB);
            Graphics2D dibujo = marco.createGraphics();
            dibujo.setRenderingHint(RenderingHints.KEY_INTERPOLATION,
                    RenderingHints.VALUE_INTERPOLATION_BICUBIC);
            int fw = medida(anchoFoto);
            int fh = medida(altoFoto);
            double factor = Math.max((double) fw / original.getWidth(), (double) fh / original.getHeight());
            int iw = (int) Math.round(original.getWidth() * factor);
            int ih = (int) Math.round(original.getHeight() * factor);
            dibujo.clipRect(medida(dx), medida(dy), fw, fh);
            dibujo.drawImage(original, medida(dx) + (fw - iw) / 2, medida(dy) + (fh - ih) / 2, iw, ih, null);
            dibujo.dispose();
            JLabel imagen = new JLabel(new ImageIcon(marco));
            imagen.getAccessibleContext().setAccessibleName(descripcion);
            imagen.setToolTipText(descripcion);
            colocar(imagen, x, y, ancho, alto);
            return imagen;
        } catch (Exception error) {
            throw new IllegalStateException("No se pudo cargar " + archivo, error);
        }
    }
}


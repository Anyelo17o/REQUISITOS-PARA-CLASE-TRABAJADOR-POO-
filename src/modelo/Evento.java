package modelo;

import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class Evento {

    private static final Locale LOCALE = Locale.forLanguageTag("es-CO");
    private static final DateTimeFormatter FORMATO_FECHA =
            DateTimeFormatter.ofPattern("d 'de' MMMM 'de' uuuu", LOCALE);

    private final String nombre;
    private final int precio;
    private final String imagen;
    private final LocalDate fecha;

    // EVENTOS QUE APARECEN EN LOS AFICHES
    public static final Evento PACIFICO = new Evento("Festival de Música del Pacífico", 85000,
            "pacifico.png", LocalDate.of(2026, 12, 12));
    public static final Evento SALSA = new Evento("Noche de Salsa y Estrellas", 120000,
            "salsa.png", LocalDate.of(2026, 12, 19));
    public static final Evento FERIA = new Evento("Feria Navideña", 35000,
            "feria.png", LocalDate.of(2026, 12, 26));

    public Evento(String nombre, int precio, String imagen, LocalDate fecha) {
        this.nombre = nombre;
        this.precio = precio;
        this.imagen = imagen;
        this.fecha = fecha;
    }

    public String getnombre() {
        return nombre;
    }

    public int getprecio() {
        return precio;
    }

    public String getimagen() {
        return imagen;
    }

    public String getFechaFormateada() {
        return fecha.format(FORMATO_FECHA);
    }

    public static String formatearPrecio(int valor) {
        return "$" + NumberFormat.getIntegerInstance(LOCALE).format(valor) + " COP";
    }

    @Override
    public String toString() {
        return nombre;
    }
}


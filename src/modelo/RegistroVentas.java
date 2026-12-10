package modelo;

import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class RegistroVentas {

    public static final int LIMITE_POR_CEDULA = 3;
    private static final DateTimeFormatter FECHA_COMPRA =
            DateTimeFormatter.ofPattern("dd/MM/uuuu HH:mm:ss").withZone(ZoneId.of("America/Bogota"));

    private final Map<String, Integer> boletasPorCedula = new HashMap<>();
    private final List<String> comprasConfirmadas = new ArrayList<>();

    public synchronized int disponibles(String cedula) {
        return LIMITE_POR_CEDULA - boletasPorCedula.getOrDefault(cedula, 0);
    }

    public synchronized void registrar(String cedula, int cantidad, String detalle)
            throws CupoInsuficienteException {
        if (cantidad < 1 || cantidad > LIMITE_POR_CEDULA) {
            throw new IllegalArgumentException("Cantidad de boletas fuera del rango permitido");
        }

        int compradas = boletasPorCedula.getOrDefault(cedula, 0);
        int disponibles = LIMITE_POR_CEDULA - compradas;
        if (cantidad > disponibles) {
            throw new CupoInsuficienteException(disponibles);
        }
        String fecha = FECHA_COMPRA.format(Instant.now());
        comprasConfirmadas.add("Fecha de compra: " + fecha + "\n" + detalle);
        boletasPorCedula.put(cedula, compradas + cantidad);
    }

    public synchronized String historial() {
        return String.join("\n\n", comprasConfirmadas);
    }

    public static class CupoInsuficienteException extends Exception {
        private final int disponibles;

        public CupoInsuficienteException(int disponibles) {
            this.disponibles = disponibles;
        }

        public int getDisponibles() {
            return disponibles;
        }
    }
}


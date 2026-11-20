package validacion;

import java.util.regex.Pattern;

public class ValidadorPersonaje {

    private static final Pattern PATRON_ID = Pattern.compile("^PER-\\d{3}$");
    private static final Pattern PATRON_NOMBRE = Pattern.compile("^[A-ZÁÉÍÓÚÑ][a-zA-ZáéíóúñÑ0-9\\s]{2,24}$");
    private static final Pattern PATRON_IMAGEN = Pattern.compile("^.+\\.(png|jpg|jpeg)$", Pattern.CASE_INSENSITIVE);

    public static boolean esIdValido(String id) {
        return id != null && PATRON_ID.matcher(id.trim()).matches();
    }

    public static boolean esNombreValido(String nombre) {
        return nombre != null && PATRON_NOMBRE.matcher(nombre.trim()).matches();
    }

    public static boolean esImagenValida(String ruta) {
        return ruta != null && PATRON_IMAGEN.matcher(ruta.trim()).matches();
    }

    public static void validarEstadisticas(int vida, int fuerza, int poder, int defensa) {
        if (vida > 1000 || vida < 50) {
            throw new IllegalArgumentException("Vida fuera de rango.");
        }
        if (fuerza > 250 || fuerza < 10) {
            throw new IllegalArgumentException("Fuerza fuera de rango.");
        }
        if (poder > 250 || poder < 10) {
            throw new IllegalArgumentException("Poder fuera de rango.");
        }
        if (defensa > 150 || defensa < 0) {
            throw new IllegalArgumentException("Defensa fuera de rango.");
        }
    }
}

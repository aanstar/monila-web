package co.com.monila.util;

import java.util.regex.Pattern;

/** Reglas de validación de los formularios del módulo de usuarios. */
public final class Validador {

    private static final Pattern CORREO = Pattern.compile("^[\\w.+-]+@[\\w-]+(\\.[\\w-]+)+$");
    private static final Pattern CEDULA = Pattern.compile("^\\d{6,10}$");
    private static final Pattern TELEFONO = Pattern.compile("^3\\d{9}$");

    private Validador() { }

    public static boolean nombreValido(String s) {
        return s != null && s.trim().length() >= 3 && s.trim().length() <= 100;
    }

    public static boolean correoValido(String s) {
        return s != null && CORREO.matcher(s.trim()).matches();
    }

    public static boolean cedulaValida(String s) {
        return s != null && CEDULA.matcher(s.trim()).matches();
    }

    public static boolean telefonoValido(String s) {
        return s != null && TELEFONO.matcher(s.trim()).matches();
    }

    /** Mínimo 8 caracteres, con mayúscula, minúscula y número. */
    public static boolean claveValida(String s) {
        return s != null && s.length() >= 8
                && s.chars().anyMatch(Character::isUpperCase)
                && s.chars().anyMatch(Character::isLowerCase)
                && s.chars().anyMatch(Character::isDigit);
    }

    public static boolean rolValido(String s) {
        return "cliente".equals(s) || "administrador".equals(s) || "cajero".equals(s)
                || "cocina".equals(s) || "domiciliario".equals(s);
    }
}

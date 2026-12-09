package com.escuela.expedientes;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public final class ValidadorExpediente {

    public static final int MATRICULA_MIN = 10_000_000;
    public static final int MATRICULA_MAX = 99_999_999;
    public static final int SEMESTRE_MIN = 1;
    public static final int SEMESTRE_MAX = 12;
    public static final double PROMEDIO_MIN = 0.0;
    public static final double PROMEDIO_MAX = 10.0;

    private static final Pattern PATRON_NOMBRE = Pattern.compile("^[A-Za-zÁÉÍÓÚÜÑáéíóúüñ]+([ '-][A-Za-zÁÉÍÓÚÜÑáéíóúüñ]+)*$");
    private static final Pattern PATRON_CORREO = Pattern.compile("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");

    private ValidadorExpediente() {
    }

    public static List<String> validarDatos(
            int matricula,
            String nombreCompleto,
            String correoInstitucional,
            int semestre,
            double promedio,
            char turno
    ) {
        List<String> errores = new ArrayList<>();

        if (matricula < MATRICULA_MIN || matricula > MATRICULA_MAX) {
            errores.add("Matricula fuera de rango (" + MATRICULA_MIN + " a " + MATRICULA_MAX + ").");
        }
        if (semestre < SEMESTRE_MIN || semestre > SEMESTRE_MAX) {
            errores.add("Semestre fuera de rango (" + SEMESTRE_MIN + " a " + SEMESTRE_MAX + ").");
        }
        if (Double.isNaN(promedio) || Double.isInfinite(promedio)
                || promedio < PROMEDIO_MIN || promedio > PROMEDIO_MAX) {
            errores.add("Promedio fuera de rango (" + PROMEDIO_MIN + " a " + PROMEDIO_MAX + ").");
        }

        if (nombreCompleto == null || nombreCompleto.trim().isEmpty()) {
            errores.add("El nombre completo es obligatorio.");
        } else {
            String nombreLimpio = nombreCompleto.trim();
            if (nombreLimpio.length() < 3 || nombreLimpio.length() > 100
                    || !PATRON_NOMBRE.matcher(nombreLimpio).matches()) {
                errores.add("Formato de nombre invalido (use solo letras y espacios, 3 a 100 caracteres).");
            }
        }

        if (correoInstitucional == null || correoInstitucional.trim().isEmpty()) {
            errores.add("El correo institucional es obligatorio.");
        } else {
            String correoLimpio = correoInstitucional.trim();
            if (!PATRON_CORREO.matcher(correoLimpio).matches()) {
                errores.add("Formato de correo electronico invalido.");
            }
        }

        char turnoUpper = Character.toUpperCase(turno);
        if (turnoUpper != 'M' && turnoUpper != 'V') {
            errores.add("Turno invalido: solo se permite 'M' (Matutino) o 'V' (Vespertino).");
        }

        return errores;
    }
}
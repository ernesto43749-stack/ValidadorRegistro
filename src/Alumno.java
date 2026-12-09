package com.escuela.expedientes;

import java.util.List;
import java.util.Locale;

public class Alumno {

    private final int matricula;
    private final String nombreCompleto;
    private final String correoInstitucional;
    private final int semestre;
    private final double promedio;
    private final boolean becaActiva;
    private final char turno;

    public Alumno(
            int matricula,
            String nombreCompleto,
            String correoInstitucional,
            int semestre,
            double promedio,
            boolean becaActiva,
            char turno
    ) {
        List<String> errores = com.escuela.expedientes.ValidadorExpediente.validarDatos(
                matricula, nombreCompleto, correoInstitucional, semestre, promedio, turno
        );
        if (!errores.isEmpty()) {
            throw new IllegalArgumentException("Expediente invalido: " + String.join(" | ", errores));
        }

        this.matricula = matricula;
        this.nombreCompleto = nombreCompleto.trim();
        this.correoInstitucional = correoInstitucional.trim().toLowerCase(Locale.ROOT);
        this.semestre = semestre;
        this.promedio = promedio;
        this.becaActiva = becaActiva;
        this.turno = Character.toUpperCase(turno);
    }

    public int getMatricula() {
        return matricula;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public String getCorreoInstitucional() {
        return correoInstitucional;
    }

    public int getSemestre() {
        return semestre;
    }

    public double getPromedio() {
        return promedio;
    }

    public boolean isBecaActiva() {
        return becaActiva;
    }

    public char getTurno() {
        return turno;
    }

    @Override
    public String toString() {
        return String.format(
                Locale.US,
                "Alumno{matricula=%d, nombre='%s', correo='%s', semestre=%d, promedio=%.2f, becaActiva=%s, turno='%c'}",
                matricula, nombreCompleto, correoInstitucional, semestre, promedio, becaActiva, turno
        );
    }
}
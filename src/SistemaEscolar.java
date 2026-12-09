package com.escuela.expedientes;

import java.util.Arrays;

public class SistemaEscolar {

    private final com.escuela.expedientes.Alumno[] expedientes;
    private int totalRegistrados;

    public SistemaEscolar(int capacidadMaxima) {
        if (capacidadMaxima <= 0) {
            throw new IllegalArgumentException("La capacidad maxima debe ser mayor que 0.");
        }
        this.expedientes = new com.escuela.expedientes.Alumno[capacidadMaxima];
        this.totalRegistrados = 0;
    }

    public boolean registrarAlumno(com.escuela.expedientes.Alumno nuevoAlumno) {
        if (nuevoAlumno == null) {
            return false;
        }
        if (totalRegistrados >= expedientes.length) {
            return false;
        }
        if (buscarIndicePorMatricula(nuevoAlumno.getMatricula()) != -1) {
            return false;
        }

        expedientes[totalRegistrados] = nuevoAlumno;
        totalRegistrados++;
        return true;
    }

    public com.escuela.expedientes.Alumno buscarPorMatricula(int matricula) {
        int indice = buscarIndicePorMatricula(matricula);
        return (indice != -1) ? expedientes[indice] : null;
    }

    public boolean eliminarPorMatricula(int matricula) {
        int indice = buscarIndicePorMatricula(matricula);
        if (indice == -1) {
            return false;
        }

        for (int i = indice; i < totalRegistrados - 1; i++) {
            expedientes[i] = expedientes[i + 1];
        }
        expedientes[totalRegistrados - 1] = null;
        totalRegistrados--;
        return true;
    }

    public double calcularPromedioGeneral() {
        if (totalRegistrados == 0) {
            return 0.0;
        }
        double suma = 0.0;
        for (int i = 0; i < totalRegistrados; i++) {
            suma += expedientes[i].getPromedio();
        }
        return suma / totalRegistrados;
    }

    public com.escuela.expedientes.Alumno[] obtenerExpedientesActivos() {
        return Arrays.copyOf(expedientes, totalRegistrados);
    }

    public int getTotalRegistrados() {
        return totalRegistrados;
    }

    public int getCapacidadMaxima() {
        return expedientes.length;
    }

    private int buscarIndicePorMatricula(int matricula) {
        for (int i = 0; i < totalRegistrados; i++) {
            if (expedientes[i].getMatricula() == matricula) {
                return i;
            }
        }
        return -1;
    }
}
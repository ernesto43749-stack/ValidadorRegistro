package com.escuela.expedientes;

import java.util.Locale;
import java.util.Scanner;

public class MenuConsola {

    private final com.escuela.expedientes.SistemaEscolar sistema;
    private final Scanner scanner;

    public MenuConsola(com.escuela.expedientes.SistemaEscolar sistema) {
        this.sistema = sistema;
        this.scanner = new Scanner(System.in);
        this.scanner.useLocale(Locale.US);
    }

    public void iniciar() {
        boolean ejecutando = true;

        while (ejecutando) {
            imprimirMenu();
            int opcion = leerEntero("Seleccione una opcion: ");

            switch (opcion) {
                case 1:
                    opcionRegistrar();
                    break;
                case 2:
                    opcionConsultar();
                    break;
                case 3:
                    opcionListar();
                    break;
                case 4:
                    opcionEliminar();
                    break;
                case 5:
                    ejecutando = false;
                    System.out.println("Saliendo del sistema escolar. Hasta pronto.");
                    break;
                default:
                    System.out.println("Opcion no valida. Elija entre 1 y 5.");
                    break;
            }
        }
    }

    private void imprimirMenu() {
        System.out.println("\n=== SISTEMA ESCOLAR DE EXPEDIENTES ===");
        System.out.println("1. Registrar alumno");
        System.out.println("2. Consultar alumno por matricula");
        System.out.println("3. Listar expedientes activos");
        System.out.println("4. Eliminar alumno por matricula");
        System.out.println("5. Salir");
    }

    private void opcionRegistrar() {
        System.out.println("\n--- Nuevo expediente ---");
        int matricula = leerEntero("Matricula (8 digitos): ");
        String nombre = leerTexto("Nombre completo: ");
        String correo = leerTexto("Correo institucional: ");
        int semestre = leerEntero("Semestre (1 a 12): ");
        double promedio = leerDecimal("Promedio (0.0 a 10.0): ");
        boolean becaActiva = leerBooleano("Beca activa (s/n): ");
        char turno = leerTurno("Turno ('M' matutino / 'V' vespertino): ");

        try {
            com.escuela.expedientes.Alumno alumno = new com.escuela.expedientes.Alumno(matricula, nombre, correo, semestre, promedio, becaActiva, turno);
            if (sistema.registrarAlumno(alumno)) {
                System.out.println("[EXITO] Expediente registrado correctamente.");
            } else {
                System.out.println("[RECHAZADO] No se registro: capacidad llena o matricula duplicada.");
            }
        } catch (IllegalArgumentException ex) {
            System.out.println("[ERROR DE VALIDACION] " + ex.getMessage());
        }
    }

    private void opcionConsultar() {
        System.out.println("\n--- Consultar expediente ---");
        int matricula = leerEntero("Ingrese la matricula a buscar: ");
        com.escuela.expedientes.Alumno encontrado = sistema.buscarPorMatricula(matricula);

        if (encontrado != null) {
            System.out.println("Expediente encontrado: " + encontrado);
        } else {
            System.out.println("No existe ningun expediente con la matricula " + matricula + ".");
        }
    }

    private void opcionListar() {
        System.out.println("\n--- Expedientes registrados ---");
        com.escuela.expedientes.Alumno[] activos = sistema.obtenerExpedientesActivos();

        if (activos.length == 0) {
            System.out.println("No hay alumnos registrados en el sistema.");
            return;
        }

        for (int i = 0; i < activos.length; i++) {
            System.out.println((i + 1) + ". " + activos[i]);
        }
        System.out.println("Ocupacion: " + sistema.getTotalRegistrados() + "/" + sistema.getCapacidadMaxima());
        System.out.printf(Locale.US, "Promedio general: %.2f%n", sistema.calcularPromedioGeneral());
    }

    private void opcionEliminar() {
        System.out.println("\n--- Eliminar expediente ---");
        int matricula = leerEntero("Ingrese la matricula a eliminar: ");

        if (sistema.eliminarPorMatricula(matricula)) {
            System.out.println("[EXITO] Expediente con matricula " + matricula + " eliminado.");
        } else {
            System.out.println("[AVISO] No se encontro un expediente con la matricula " + matricula + ".");
        }
    }

    private int leerEntero(String prompt) {
        while (true) {
            System.out.print(prompt);
            String entrada = scanner.nextLine().trim();
            try {
                return Integer.parseInt(entrada);
            } catch (NumberFormatException ex) {
                System.out.println("Entrada invalida: escriba un numero entero.");
            }
        }
    }

    private double leerDecimal(String prompt) {
        while (true) {
            System.out.print(prompt);
            String entrada = scanner.nextLine().trim();
            try {
                return Double.parseDouble(entrada);
            } catch (NumberFormatException ex) {
                System.out.println("Entrada invalida: escriba un numero decimal (ejemplo: 9.25).");
            }
        }
    }

    private String leerTexto(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }

    private boolean leerBooleano(String prompt) {
        while (true) {
            System.out.print(prompt);
            String resp = scanner.nextLine().trim().toLowerCase(Locale.ROOT);
            if (resp.equals("s") || resp.equals("si") || resp.equals("true") || resp.equals("1")) {
                return true;
            }
            if (resp.equals("n") || resp.equals("no") || resp.equals("false") || resp.equals("0")) {
                return false;
            }
            System.out.println("Respuesta invalida: escriba 's' para si o 'n' para no.");
        }
    }

    private char leerTurno(String prompt) {
        while (true) {
            System.out.print(prompt);
            String resp = scanner.nextLine().trim();
            if (resp.length() == 1) {
                return resp.charAt(0);
            }
            System.out.println("Entrada invalida: escriba un solo caracter ('M' o 'V').");
        }
    }
}
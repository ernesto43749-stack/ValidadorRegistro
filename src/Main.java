package com.escuela.expedientes;

public class Main {

    public static void main(String[] args) {
        com.escuela.expedientes.SistemaEscolar sistema = new com.escuela.expedientes.SistemaEscolar(50);
        com.escuela.expedientes.MenuConsola menu = new com.escuela.expedientes.MenuConsola(sistema);
        menu.iniciar();
    }
}
package ar.org.centro8.curso.test;

import ar.org.centro8.curso.gestion.Concesionaria;

public class TestConcesionaria {

    public static void main(String[] args) {

        Concesionaria concesionaria = new Concesionaria();
        concesionaria.cargarVehiculos();
        
        System.out.println();
        concesionaria.mostrarSalidaCompleta();
        System.out.println();
    }

}

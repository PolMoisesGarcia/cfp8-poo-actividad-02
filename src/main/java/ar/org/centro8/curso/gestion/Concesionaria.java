package ar.org.centro8.curso.gestion;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import ar.org.centro8.curso.entidades.Auto;
import ar.org.centro8.curso.entidades.Moto;
import ar.org.centro8.curso.entidades.Vehiculo;

public class Concesionaria {

    private List<Vehiculo> vehiculos;

    public Concesionaria() {
        this.vehiculos = new ArrayList<>();
    }

    public void cargarVehiculos() {
        this.vehiculos.add(new Auto("Peugeot", "206", 200000, 4));
        this.vehiculos.add(new Moto("Honda", "Titan", 60000, "125c"));
        this.vehiculos.add(new Auto("Peugeot", "208", 250000, 5));
        this.vehiculos.add(new Moto("Yamaha", "YBR", 80500.50, "160c"));
    }

    public Vehiculo obtenerVehiculoMasCaro() {
        List<Vehiculo> vehiculosOrdenados = this.vehiculos.stream()
                .sorted(Comparator.comparing(Vehiculo::getPrecio).reversed())
                .toList();
        return vehiculosOrdenados.get(0);
    }

    public Vehiculo obtenerVehiculoMasBarato() {
        List<Vehiculo> vehiculosOrdenados = this.vehiculos.stream()
                .sorted(Comparator.comparing(Vehiculo::getPrecio))
                .toList();
        return vehiculosOrdenados.get(0);
    }

    public Vehiculo obtenerVehiculoConModeloQueContiene(String texto) {
        List<Vehiculo> vehiculosFiltrados = this.vehiculos.stream()
                .filter(vehiculo -> vehiculo.contieneEnModelo(texto))
                .toList();
        return vehiculosFiltrados.get(0);
    }

    public List<Vehiculo> obtenerVehiculosOrdenadosPorPrecioDesc() {
        return this.vehiculos.stream()
                .sorted(Comparator.comparing(Vehiculo::getPrecio).reversed())
                .toList();
    }

    public List<Vehiculo> obtenerVehiculosOrdenadosPorOrdenNatural() {
        return this.vehiculos.stream()
                .sorted()
                .toList();
    }



    /**
     * MUESTRA POR CONSOLA LA SALIDA COMPLETA PEDIDA EN LA CONSIGNA.
     */
    public void mostrarSalidaCompleta() {
        mostrarResumenVehiculos();
        mostrarResumenConsultas();
        mostrarVehiculosOrdenadosPorPrecio();
        mostrarVehiculosOrdenadosNaturalmente();
    }

    private void mostrarResumenVehiculos() {
        this.vehiculos.forEach(System.out::println);
        System.out.println("=".repeat(29));
    }

    private void mostrarResumenConsultas() {
        Vehiculo vehiculoMasCaro = obtenerVehiculoMasCaro();
        Vehiculo vehiculoMasBarato = obtenerVehiculoMasBarato();
        Vehiculo vehiculoConY = obtenerVehiculoConModeloQueContiene("Y");

        System.out.println("Vehículo más caro: " + vehiculoMasCaro.getMarca() + " " + vehiculoMasCaro.getModelo());
        System.out
                .println("Vehículo más barato: " + vehiculoMasBarato.getMarca() + " " + vehiculoMasBarato.getModelo());
        System.out.println("Vehículo que contiene en el modelo la letra 'Y': " + vehiculoConY.getDescripcionCorta());

        System.out.println("=".repeat(29));
    }

    private void mostrarVehiculosOrdenadosPorPrecio() {
        System.out.println("Vehículos ordenados por precio de mayor a menor:");

        List<Vehiculo> vehiculosOrdenadosPorPrecio = obtenerVehiculosOrdenadosPorPrecioDesc();

        for (Vehiculo vehiculo : vehiculosOrdenadosPorPrecio) {
            System.out.println(vehiculo.getMarca() + " " + vehiculo.getModelo());
        }

        System.out.println("=".repeat(29));
    }

    private void mostrarVehiculosOrdenadosNaturalmente() {
        System.out.println("Vehículos ordenados por orden natural (marca, modelo, precio):");

        List<Vehiculo> vehiculosOrdenadosNaturalmente = obtenerVehiculosOrdenadosPorOrdenNatural();

        for (Vehiculo vehiculo : vehiculosOrdenadosNaturalmente) {
            System.out.println(vehiculo);
        }
    }

}

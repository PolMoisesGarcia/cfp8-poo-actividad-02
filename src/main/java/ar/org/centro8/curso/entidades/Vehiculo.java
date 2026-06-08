package ar.org.centro8.curso.entidades;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;

import ar.org.centro8.curso.interfaces.IBuscablePorModelo;
import lombok.Getter;

@Getter
public abstract class Vehiculo implements Comparable<Vehiculo>, IBuscablePorModelo {

    private String marca;
    private String modelo;
    private double precio;

    public Vehiculo(String marca, String modelo, double precio) {
        this.marca = marca;
        this.modelo = modelo;
        this.precio = precio;
    }

    /**
     * DEFINE EL ORDEN NATURAL DEL VEHICULO:
     * PRIMERO POR MARCA, LUEGO POR MODELO Y DESPUES POR PRECIO.
     */
    @Override
    public int compareTo(Vehiculo otroVehiculo) {
        int comparacion = this.marca.compareTo(otroVehiculo.getMarca());

        if (comparacion == 0) {
            comparacion = this.modelo.compareTo(otroVehiculo.getModelo());
        }

        if (comparacion == 0) {
            comparacion = Double.compare(this.precio, otroVehiculo.getPrecio());
        }

        return comparacion;
    }

    @Override
    public boolean contieneEnModelo(String texto) {
        return this.modelo.contains(texto);
    }

    /**
     * DEVUELVE EL PRECIO DEL VEHICULO FORMATEADO
     * CON PUNTO PARA MILES Y COMA PARA DECIMALES.
     */
    public String getPrecioFormateado() {
        DecimalFormatSymbols simbolos = new DecimalFormatSymbols();
        simbolos.setGroupingSeparator('.');
        simbolos.setDecimalSeparator(',');

        DecimalFormat formato = new DecimalFormat("#,##0.00", simbolos);

        return formato.format(this.precio);
    }

    /**
     * DEVUELVE UNA DESCRIPCION BREVE DEL VEHICULO.
     * USADA EN EL MÉTODO mostrarResumenConsultas().
     */
    public String getDescripcionCorta() {
        return this.marca + " " + this.modelo + " $" + getPrecioFormateado();
    }

    @Override
    public abstract String toString();

}

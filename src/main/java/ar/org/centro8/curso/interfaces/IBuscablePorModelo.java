package ar.org.centro8.curso.interfaces;

public interface IBuscablePorModelo {

    /**
     * INDICA SI EL MODELO DEL VEHICULO CONTIENE EL TEXTO RECIBIDO.
     * SE UTILIZA PARA BUSQUEDAS POR MODELO DE VEHICULO.
     */
    boolean contieneEnModelo(String texto);

}

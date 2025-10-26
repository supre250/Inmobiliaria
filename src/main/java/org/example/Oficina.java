package org.example;
/*
 * @autor: Esteban Mosquera
 * version: 1.0
 * Fecha: 2025-10-26
 * Descripcion: Clase concreta que modela una Oficina.
 * Hereda de Local y añade un booleano para saber si es del gobierno.
 * Calcula el precio de venta basado en 450 por m2.
 *
 */
public class Oficina extends Local {
    private static final double VALOR_METRO_CUADRADO = 450.0;
    protected boolean esGobierno;

    // Constructor de la clase Oficina
    public Oficina(int identificadorInmobiliario, int area, String direccion, TipoLocal localizacion, boolean esGobierno) {
        super(identificadorInmobiliario, area, direccion, localizacion);
        this.esGobierno = esGobierno;
        this.precioVenta = this.area * VALOR_METRO_CUADRADO;
    }

    @Override
    public void imprimir() {
        super.imprimir(); // Imprime datos de Local
        System.out.println("Es del Gobierno: " + (esGobierno ? "Sí" : "No"));
    }
}

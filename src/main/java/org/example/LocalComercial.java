package org.example;
/*
 * @autor: Esteban Mosquera
 * version: 1.0
 * Fecha: 2025-10-26
 * Descripcion: Clase concreta que modela un Local Comercial.
 * Hereda de Local y añade el nombre del centro comercial.
 * Calcula el precio de venta basado en 400 por m2.
 */

public class LocalComercial extends Local{
    // Valor por metro cuadrado específico para este tipo
    private static final double VALOR_METRO_CUADRADO = 400.0;
    protected String centroComercial;
    // Constructor de la clase LocalComercial
    public LocalComercial(int identificadorInmobiliario, int area, String direccion, TipoLocal localizacion, String centroComercial) {
        super(identificadorInmobiliario, area, direccion, localizacion);
        this.centroComercial = centroComercial;
        this.precioVenta = this.area * VALOR_METRO_CUADRADO;
    }

    @Override
    public void imprimir() {
        super.imprimir(); // Imprime datos de Local
        System.out.println("Centro Comercial: " + centroComercial);
    }
}

package org.example;
/*
 * @autor: Esteban Mosquera
 * version: 1.0
 * Fecha: 2025-10-26
 * Descripcion: Clase concreta que modela un Apartaestudio.
 * Hereda de Apartamento y asume 1 sola habitación por definición.
 * Calcula el precio de venta basado en 200 por m2.
 *
 */
public class ApartaEstudio extends Apartamento {
    private static final double VALOR_METRO_CUADRADO = 200.0;

    public ApartaEstudio(int identificadorInmobiliario, int area, String direccion, int numeroBanos, double valorAdministracion) {
        // Se pasa '1' como número de habitaciones, según la regla
        super(identificadorInmobiliario, area, direccion,1, numeroBanos, valorAdministracion);
        this.precioVenta = this.area * VALOR_METRO_CUADRADO;
    }

    // El metodo imprimir se hereda desde Apartamento
}

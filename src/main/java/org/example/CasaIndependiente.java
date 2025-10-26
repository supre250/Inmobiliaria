package org.example;
/*
 * @autor: Esteban Mosquera
 * version: 1.0
 * Fecha: 2025-10-26
 * Descripcion: Clase concreta que modela una Casa Urbana Independiente.
 * Hereda de CasaUrbana y no añade atributos nuevos.
 * Calcula el precio de venta basado en 400 por m2.
 *
 */

public class CasaIndependiente extends CasaUrbana {
    private static final double VALOR_METRO_CUADRADO = 400.0;

    public CasaIndependiente(int identificadorInmobiliario, int area, String direccion, int numeroHabitaciones, int numeroBanos, int numeroPisos) {
        super(identificadorInmobiliario, area, direccion, numeroHabitaciones, numeroBanos, numeroPisos);
        this.precioVenta = this.area * VALOR_METRO_CUADRADO;
    }
}

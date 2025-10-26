package org.example;
/*
 * @autor: Esteban Mosquera
 * version: 1.0
 * Fecha: 2025-10-26
 * Descripcion: concreta que modela un Apartamento Familiar.
 * Hereda de Apartamento.
 * Calcula el precio de venta basado en 300 por m2.
 */

public class ApartamentoFamiliar extends Apartamento{
    private static final double VALOR_METRO_CUADRADO = 300.0;

    public ApartamentoFamiliar(int identificadorInmobiliario, int area, String direccion, int numeroHabitaciones, int numeroBanos, double valorAdministracion) {
        super(identificadorInmobiliario, area, direccion, numeroHabitaciones, numeroBanos, valorAdministracion);
        this.precioVenta = this.area * VALOR_METRO_CUADRADO;
    }

    // El metodo imprimir se hereda desde Apartamento
}

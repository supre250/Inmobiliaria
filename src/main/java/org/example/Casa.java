package org.example;

/*
 * @autor: Esteban Mosquera
 * version: 1.0
 * Fecha: 2025-10-26
 * Descripcion: Clase abstracta que modela una Casa (sea Rural o Urbana).
 * Hereda de InmuebleVivienda y añade el atributo de cantidad de pisos.
 */

public abstract class Casa extends InmuebleVivienda{
    protected int numeroPisos;
    // Constructor de la clase Casa
    public Casa(int identificadorInmobiliario, int area, String direccion, int numeroHabitaciones, int numeroBanos, int numeroPisos) {
        super(identificadorInmobiliario, area, direccion, numeroHabitaciones, numeroBanos);
        this.numeroPisos = numeroPisos;
    }

    @Override
    public void imprimir() {
        super.imprimir(); // Imprime datos de InmuebleVivienda
        System.out.println("Número de Pisos: " + numeroPisos);
    }
}

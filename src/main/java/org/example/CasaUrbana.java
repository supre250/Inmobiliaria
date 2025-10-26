package org.example;
/*
 * @autor: Esteban Mosquera
 * version: 1.0
 * Fecha: 2025-10-26
 * Descripcion: Clase abstracta que modela una Casa Urbana.
 * Sirve como clase base para CasaConjuntoCerrado y CasaIndependiente.
 * Hereda de Casa.
 */

public abstract class CasaUrbana extends Casa{

    public CasaUrbana(int identificadorInmobiliario, int area, String direccion, int numeroHabitaciones, int numeroBanos, int numeroPisos){
        super(identificadorInmobiliario, area, direccion, numeroHabitaciones, numeroBanos, numeroPisos);
    }
    // El metodo imprimir se hereda desde Casa y se sobreescribe
}

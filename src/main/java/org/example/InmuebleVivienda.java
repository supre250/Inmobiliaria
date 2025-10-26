package org.example;
/*
 * @autor: Esteban Mosquera
 * version: 1.0
 * Fecha: 2025-10-26
 * Descripcion: Clase abstracta que modela un Inmueble destinado a Vivienda.
 * Hereda de Inmueble y añade atributos comunes a las viviendas,
 * como número de habitaciones y número de baños.
 *
 */
public abstract class InmuebleVivienda extends Inmueble{
    protected int numeroHabitaciones;
    protected int numeroBanos;

    public  InmuebleVivienda(int identificadorInmobiliario, int area, String direccion,int numeroHabitaciones, int NumeroBanos){
        super(identificadorInmobiliario, area, direccion);
        this.numeroHabitaciones = numeroHabitaciones;
        this.numeroBanos = numeroBanos;
    }

    /**
     * Sobreescribe el metodo imprimir para aniadir sus prpios atributos
     */
    @Override
    public void imprimir() {
        super.imprimir(); // Imprime datos del padre (Inmueble)
        System.out.println("Habitaciones: " + numeroHabitaciones);
        System.out.println("Baños: " + numeroBanos);
    }
}

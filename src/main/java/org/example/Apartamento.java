package org.example;
/*
 * @autor: Esteban Mosquera
 * version: 1.0
 * Fecha: 2025-10-26
 * Descripcion: Clase abstracta que modela un Apartamento (Familiar o Apartaestudio).
 * Hereda de InmuebleVivienda y añade el atributo de valor de administración.
 */
public abstract class Apartamento extends InmuebleVivienda{
    protected double valorAdministracion;

    public Apartamento(int identificadorInmobiliario, int area, String direccion, int numeroHabitaciones, int numeroBanos, double valorAdministracion) {
        super(identificadorInmobiliario, area, direccion, numeroHabitaciones, numeroBanos);
        this.valorAdministracion = valorAdministracion;
    }
    // El metodo imprimir se hereda desde InmuebleVivienda y se sobreescribe
    @Override
    public void imprimir() {
        super.imprimir(); // Imprime datos de InmuebleVivienda
        System.out.printf("Valor Administración: $%,.2f%n", valorAdministracion);
    }
}

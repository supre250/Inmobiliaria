package org.example;
/*
 * @autor: Esteban Mosquera
 * version: 1.0
 * Fecha: 2025-10-26
 * Descripcion: Clase concreta que modela una Casa Rural.
 * Hereda de Casa y añade atributos específicos como distancia a la capital
 * y altitud. Calcula el precio de venta basado en 200 por m2.
 *
 */
public class CasaRural extends Casa{
    // Valor por metro cuadrado específico para este tipo [cite: 20]
    private static final double VALOR_METRO_CUADRADO = 200.0;

    protected int distanciaCabecera;
    protected int altitud;

    public CasaRural(int identificadorInmobiliario, int area, String direccion, int numeroHabitaciones, int numeroBanos, int numeroPisos, int distanciaCabecera, int altitud) {
        super(identificadorInmobiliario, area, direccion, numeroHabitaciones, numeroBanos, numeroPisos);
        this.distanciaCabecera = distanciaCabecera;
        this.altitud = altitud;
        // Calcula el precio de venta al construir [cite: 19]
        this.precioVenta = this.area * VALOR_METRO_CUADRADO;
    }
    // El metodo imprimir se hereda desde Casa y se sobreescribe
    @Override
    public void imprimir() {
        super.imprimir(); // Imprime datos de Casa
        System.out.println("Distancia a Cabecera: " + distanciaCabecera + " km");
        System.out.println("Altitud (msnm): " + altitud);
    }
}

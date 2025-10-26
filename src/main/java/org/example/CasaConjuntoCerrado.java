package org.example;
/*
 * @autor: Esteban Mosquera
 * version: 1.0
 * Fecha: 2025-10-26
 * Descripcion: Clase concreta que modela una Casa Urbana en Conjunto Cerrado.
 * Hereda de CasaUrbana y añade atributos de administración y áreas comunes
 * (piscinas, campos deportivos).
 * Calcula el precio de venta basado en 350 por m2.
 */

public class CasaConjuntoCerrado extends CasaUrbana{
    // Valor por metro cuadrado específico para este tipo [cite: 20]
    private static final double VALOR_METRO_CUADRADO = 350.0;
            // Atributos específicos de CasaConjuntoCerrado
            protected double valorAdministracion;
            protected boolean tienePiscina;
            protected boolean tieneCamposDeportivos;

    public CasaConjuntoCerrado(int identificadorInmobiliario, int area, String direccion, int numeroHabitaciones, int numeroBanos, int numeroPisos, double valorAdministracion, boolean tienePiscina, boolean tieneCamposDeportivos) {
        super(identificadorInmobiliario, area, direccion, numeroHabitaciones, numeroBanos, numeroPisos);
        this.valorAdministracion = valorAdministracion;
        this.tienePiscina = tienePiscina;
        this.tieneCamposDeportivos = tieneCamposDeportivos;
        this.precioVenta = this.area * VALOR_METRO_CUADRADO;
    }
    // El metodo imprimir se hereda desde CasaUrbana y se sobreescribe
    @Override
    public void imprimir() {
        super.imprimir(); // Imprime datos de Casa
        System.out.printf("Valor Administración: $%,.2f%n", valorAdministracion);
        System.out.println("Tiene Piscina: " + (tienePiscina ? "Sí" : "No"));
        System.out.println("Tiene Campos Deportivos: " + (tieneCamposDeportivos ? "Sí" : "No"));
    }
}

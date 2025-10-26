package org.example;
/*
 * @autor: Esteban Mosquera
 * version: 1.0
 * Fecha: 2025-10-26
 * Descripcion: Clase base abstracta que modela un Inmueble.
 * Contiene los atributos comunes a todos los tipos de inmuebles,
 * como identificador (entero), área (entero) y dirección (String).
 *
 */
public class Inmueble {
    protected int identificadorInmobiliario;
    protected int area; //area en metros cuadrados
    protected String direccion;

    // El precio de venta será calculado por las subclases [cite: 19]
    protected double precioVenta;

    /**
     * Constructor de la clase Inmueble
     */
    public Inmueble(int identificadorInmobiliario, int area, String direccion) {
        this.identificadorInmobiliario = identificadorInmobiliario;
        this.area = area;
        this.direccion = direccion;
    }

    /**
     * Metodo para imprimir los datos del inmueble
     * Será sobreescrito por las clases hijas.
     */
    public void imprimir() {
        System.out.println("Identificador: " + identificadorInmobiliario);
        System.out.println("Área (m2): " + area);
        System.out.println("Dirección: " + direccion);
        // Formatea el precio de venta para mostrarlo
        System.out.printf("Precio de Venta: $%,.2f%n", precioVenta);
    }
}

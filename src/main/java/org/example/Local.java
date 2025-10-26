package org.example;

/*
 * @autor: Esteban Mosquera
 * version: 1.0
 * Fecha: 2025-10-26
 * Descripcion: Clase abstracta que modela un Local (Comercial u Oficina).
 * Hereda de Inmueble y añade el atributo de localización (interno o calle).
 *
 */

public abstract class Local extends Inmueble{
    protected TipoLocal localizacion;

    public Local(int identificadorInmobiliario, int area, String direccion, TipoLocal localizacion) {
        super(identificadorInmobiliario, area, direccion);
        this.localizacion = localizacion;
    }

    @Override
    public void imprimir() {
        super.imprimir(); // Imprime datos del padre (Inmueble)
        System.out.println("Localización: " + localizacion);
    }

}

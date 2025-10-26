package org.example;
import java.util.ArrayList;

/*
 * @autor: Esteban Mosquera
 * version: 1.0
 * Fecha: 2025-10-26
 *  Descripcion: Clase principal para probar el modelo de Inmobiliaria.
 * Crea instancias de todas las clases concretas de inmuebles,
 * las almacena en un ArrayList y demuestra el polimorfismo
 * llamando al metodo imprimir de cada objeto.
 */
public class Main {
    public static void main(String[] args) {
        ArrayList<Inmueble> listaInmuebles = new ArrayList<>();

        // Crear instancias de cada tipo de inmueble concreto
        Inmueble casaRural = new CasaRural(1, 150, "Calle Falsa 123", 3, 2, 1, 50, 1500);

        Inmueble casaConjunto = new CasaConjuntoCerrado(2, 200, "Av. Siempre Viva 456", 4, 3, 2, 500.0, true, true);

        Inmueble casaIndep = new CasaIndependiente(3, 220, "El Roble 789", 5, 4, 3);

        Inmueble aptoFamiliar = new ApartamentoFamiliar(4, 120, "Girasoles 101, Apto 302", 3, 2, 300.0);

        Inmueble apartaestudio = new ApartaEstudio(5, 50, "El Sol 202, Apto 1001", 1, 150.0);

        Inmueble localCom = new LocalComercial(6, 80, "C.C. El Gran Centro, Local 15", TipoLocal.INTERNO, "El Gran Centro");

        Inmueble oficina = new Oficina(7, 65, "Edificio Central, Piso 10", TipoLocal.CALLE, true);

        // Añadir todos los inmuebles a la lista
        listaInmuebles.add(casaRural);
        listaInmuebles.add(casaConjunto);
        listaInmuebles.add(casaIndep);
        listaInmuebles.add(aptoFamiliar);
        listaInmuebles.add(apartaestudio);
        listaInmuebles.add(localCom);
        listaInmuebles.add(oficina);

        // Recorrer la lista e imprimir los datos de cada inmueble
        for (Inmueble inmueble : listaInmuebles) {
            inmueble.imprimir();
            System.out.println("----------------------------------------");
        }
    }
}
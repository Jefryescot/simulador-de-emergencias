/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.simuladordeemergencia;

import java.util.ArrayList;
import java.util.Random;
/**
 *
 * @author JefryED
 */
public class GestorEmergencias {
    ArrayList<Emergencia> emergencias = new ArrayList<>();

    Random random = new Random();

    int cantidadGenerada = 0;

    public Emergencia generarEmergencia(Grafo ciudad) {

        // Impedir una cuarta emergencia
        if (cantidadGenerada >= 3) {
            System.out.println(
                "Limite de 3 emergencias alcanzado");
            return null;
        }

        // Comprobar que la ciudad tenga vertices
        if (ciudad == null || ciudad.vertices.isEmpty()) {
            System.out.println("La ciudad esta vacia");
            return null;
        }

        // Elegir un tipo de emergencia aleatorio
        int numero = random.nextInt(3);

        String tipo;

        if (numero == 0) {
            tipo = "Accidente";
        } else if (numero == 1) {
            tipo = "Incendio";
        } else {
            tipo = "Asalto";
        }

        // Elegir una interseccion aleatoria
        int posicion = random.nextInt(
                ciudad.vertices.size());

        Vertice ubicacion = ciudad.vertices.get(posicion);

        // Crear la emergencia
        cantidadGenerada++;

        Emergencia nueva = new Emergencia(
                cantidadGenerada, tipo, ubicacion);

        // Almacenar la emergencia generada
        emergencias.add(nueva);

        return nueva;
    }
}

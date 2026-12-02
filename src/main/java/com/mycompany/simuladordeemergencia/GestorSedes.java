/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.simuladordeemergencia;


import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

/**
 *
 * @author JefryED
 */
public class GestorSedes {
    ArrayList<Sede> sedes = new ArrayList<>();
    Random random = new Random();

    public void generarSedes(Grafo ciudad) {

        sedes.clear();

        int cantidadVertices = ciudad.vertices.size();

        // Se necesitan al menos tres vertices
        if (cantidadVertices < 3) {
            System.out.println("No hay suficientes vertices");
            return;
        }

        // Cantidad aleatoria total entre 3 y 6
        int total = 3 + random.nextInt(
                Math.min(6, cantidadVertices) - 2);

        // Cada tipo tiene al menos una sede
        int hospitales = 1;
        int bomberos = 1;
        int policias = 1;

        // Distribuir las sedes adicionales
        for (int i = 3; i < total; i++) {

            int tipo = random.nextInt(3);

            if (tipo == 0) {
                hospitales++;
            } else if (tipo == 1) {
                bomberos++;
            } else {
                policias++;
            }
        }

        // Mezclar los vertices para evitar repeticiones
        ArrayList<Vertice> disponibles =
                new ArrayList<>(ciudad.vertices);

        Collections.shuffle(disponibles);

        int posicion = 0;
        int id = 1;

        for (int i = 0; i < hospitales; i++) {
            sedes.add(new Sede(
                    id++, "Hospital", disponibles.get(posicion++)));
        }

        for (int i = 0; i < bomberos; i++) {
            sedes.add(new Sede(
                    id++, "Bomberos", disponibles.get(posicion++)));
        }

        for (int i = 0; i < policias; i++) {
            sedes.add(new Sede(
                    id++, "Policia", disponibles.get(posicion++)));
        }
    }
    public Sede buscarSedeCercana(
        Grafo ciudad, Emergencia emergencia) {

    // Determinar el servicio necesario
    String tipoNecesario;

    if (emergencia.tipo.equals("Accidente")) {
        tipoNecesario = "Hospital";

    } else if (emergencia.tipo.equals("Incendio")) {
        tipoNecesario = "Bomberos";

    } else if (emergencia.tipo.equals("Asalto")) {
        tipoNecesario = "Policia";

    } else {
        return null;
    }

    Sede mejorSede = null;
    int menorDistancia = Integer.MAX_VALUE;

    // Revisar todas las sedes disponibles
    for (Sede sede : sedes) {

        if (sede.tipo.equals(tipoNecesario)) {

            // Calcular distancias desde esta sede
            int[] distancias =
                    ciudad.dijkstra(sede.ubicacion.id);

            // Buscar la posicion de la emergencia
            int posicion = ciudad.vertices.indexOf(
                    emergencia.ubicacion);

            if (posicion != -1) {

                int distancia = distancias[posicion];

                // Guardar la sede de menor costo
                if (distancia < menorDistancia) {

                    menorDistancia = distancia;
                    mejorSede = sede;
                }
            }
        }
    }

    return mejorSede;
}
   public Sede buscarSedeRegreso(
        Grafo ciudad, Emergencia emergencia) {

    // Determinar el servicio requerido
    String tipoNecesario;

    if (emergencia.tipo.equals("Accidente")) {
        tipoNecesario = "Hospital";

    } else if (emergencia.tipo.equals("Incendio")) {
        tipoNecesario = "Bomberos";

    } else if (emergencia.tipo.equals("Asalto")) {
        tipoNecesario = "Policia";

    } else {
        return null;
    }

    // Calcular desde el incidente hacia las sedes
    int[] distancias = ciudad.dijkstra(
            emergencia.ubicacion.id);

    Sede mejorSede = null;
    int menorDistancia = Integer.MAX_VALUE;

    for (Sede sede : sedes) {

        // Solo considerar sedes compatibles
        if (sede.tipo.equals(tipoNecesario)) {

            int posicion = ciudad.vertices.indexOf(
                    sede.ubicacion);

            if (posicion != -1) {

                int distancia = distancias[posicion];

                if (distancia < menorDistancia) {
                    menorDistancia = distancia;
                    mejorSede = sede;
                }
            }
        }
    }

    return mejorSede;
}
}

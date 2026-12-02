/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.simuladordeemergencia;

/**
 *
 * @author JefryED
 */

import java.util.ArrayList;

public class Grafo {
    ArrayList<Vertice> vertices;

    public Grafo() {
        vertices = new ArrayList<>();
    }

    public void agregarVertice(int id, int x, int y) {
        Vertice nuevo = new Vertice(id, x, y);
        vertices.add(nuevo);
    }

    public Vertice buscarVertice(int id) {
        for (Vertice v : vertices) {
            if (v.id == id) {
                return v;
            }
        }
        return null;
    }

    public void agregarArista(int origen, int destino, int peso) {

        Vertice vOrigen = buscarVertice(origen);
        Vertice vDestino = buscarVertice(destino);

        if (vOrigen != null && vDestino != null && peso >= 0) {
            Arista nueva = new Arista(vDestino, peso);
            vOrigen.calles.add(nueva);
        }
    }
    public int[] dijkstra(int origen) {

    int n = vertices.size();

    int[] distancias = new int[n];
    boolean[] visitados = new boolean[n];

    // Inicializar todas las distancias como infinito
    for (int i = 0; i < n; i++) {
        distancias[i] = Integer.MAX_VALUE;
    }

    // Buscar el vértice de origen
    int inicio = -1;

    for (int i = 0; i < n; i++) {
        if (vertices.get(i).id == origen) {
            inicio = i;
            break;
        }
    }

    // Si el origen no existe
    if (inicio == -1) {
        return distancias;
    }

    distancias[inicio] = 0;

    // Recorrer los vértices
    for (int i = 0; i < n; i++) {

        int actual = -1;

        // Buscar el vértice no visitado más cercano
        for (int j = 0; j < n; j++) {
            if (!visitados[j] &&
                (actual == -1 ||
                 distancias[j] < distancias[actual])) {

                actual = j;
            }
        }

        if (actual == -1 ||
            distancias[actual] == Integer.MAX_VALUE) {
            break;
        }

        visitados[actual] = true;

        Vertice v = vertices.get(actual);

        // Revisar las calles que salen del vértice
        for (Arista a : v.calles) {

            int destino = vertices.indexOf(a.destino);

            if (destino != -1 && !visitados[destino]) {

                long nuevaDistancia =
                    (long) distancias[actual] + a.peso;

                if (nuevaDistancia < distancias[destino]) {
                    distancias[destino] = (int) nuevaDistancia;
                }
            }
        }
    }

    return distancias;
}
    public ArrayList<Vertice> obtenerRuta(int origen, int destino) {

    ArrayList<Vertice> ruta = new ArrayList<>();

    int n = vertices.size();

    int[] distancias = new int[n];
    int[] anterior = new int[n];
    boolean[] visitados = new boolean[n];

    for (int i = 0; i < n; i++) {
        distancias[i] = Integer.MAX_VALUE;
        anterior[i] = -1;
    }

    int inicio = -1;
    int fin = -1;

    // Buscar el origen y destino
    for (int i = 0; i < n; i++) {

        if (vertices.get(i).id == origen) {
            inicio = i;
        }

        if (vertices.get(i).id == destino) {
            fin = i;
        }
    }

    if (inicio == -1 || fin == -1) {
        return ruta;
    }

    distancias[inicio] = 0;

    // Aplicar Dijkstra
    for (int i = 0; i < n; i++) {

        int actual = -1;

        for (int j = 0; j < n; j++) {

            if (!visitados[j] &&
                (actual == -1 ||
                 distancias[j] < distancias[actual])) {

                actual = j;
            }
        }

        if (actual == -1 ||
            distancias[actual] == Integer.MAX_VALUE) {
            break;
        }

        if (actual == fin) {
            break;
        }

        visitados[actual] = true;

        Vertice v = vertices.get(actual);

        for (Arista a : v.calles) {

            int siguiente = vertices.indexOf(a.destino);

            if (siguiente != -1 && !visitados[siguiente]) {

                long nuevaDistancia =
                    (long) distancias[actual] + a.peso;

                if (nuevaDistancia < distancias[siguiente]) {

                    distancias[siguiente] = (int) nuevaDistancia;
                    anterior[siguiente] = actual;
                }
            }
        }
    }

    // Si el destino es inalcanzable
    if (distancias[fin] == Integer.MAX_VALUE) {
        return ruta;
    }

    // Reconstruir el camino desde el destino
    int actual = fin;

    while (actual != -1) {

        ruta.add(0, vertices.get(actual));
        actual = anterior[actual];
    }

    return ruta;
}
}


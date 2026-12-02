/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.mycompany.simuladordeemergencia;

import java.util.ArrayList;

public class Vehiculo {

    String tipo;

    private double x;
    private double y;

    // Direccion hacia la que apunta el vehiculo
    private double angulo = 0;

    ArrayList<Vertice> ruta;

    // Constructor
    public Vehiculo(String tipo, Vertice inicio) {

        this.tipo = tipo;

        this.x = inicio.x;
        this.y = inicio.y;

        this.ruta = new ArrayList<>();
    }

    // Asignar ruta
    public void asignarRuta(ArrayList<Vertice> ruta) {
        this.ruta = ruta;
    }

    // Mover el vehiculo
    public synchronized void moverA(
            double nuevoX, double nuevoY) {

        // Calcular cuanto se mueve
        double dx = nuevoX - x;
        double dy = nuevoY - y;

        // Si cambia de posicion, actualizar giro
        if (Math.abs(dx) > 0.000001
                || Math.abs(dy) > 0.000001) {

            // Angulo de movimiento
            angulo = Math.atan2(dy, dx)
                    + Math.PI / 2;
        }

        // Actualizar posicion
        x = nuevoX;
        y = nuevoY;
    }

    // Obtener posicion actual
    public synchronized double[] obtenerPosicion() {

        return new double[]{x, y};
    }

    // Obtener orientacion actual
    public synchronized double obtenerAngulo() {

        return angulo;
    }
}

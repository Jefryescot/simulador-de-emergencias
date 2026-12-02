/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.simuladordeemergencia;

import java.util.ArrayList;
import javax.swing.SwingUtilities;

public class HiloEmergencia extends Thread {

    private final Vehiculo vehiculo;
    private final ArrayList<Vertice> ruta;
    private final MapaPanel mapa;
    private final Runnable alFinalizar;

    // Constructor
    public HiloEmergencia(
            Vehiculo vehiculo,
            ArrayList<Vertice> ruta,
            MapaPanel mapa,
            Runnable alFinalizar) {

        this.vehiculo = vehiculo;
        this.ruta = new ArrayList<>(ruta);
        this.mapa = mapa;
        this.alFinalizar = alFinalizar;
    }

    @Override
    public void run() {

        try {

            // Recorrer la ruta de vertice en vertice
            for (int i = 0; i < ruta.size() - 1; i++) {

                Vertice origen = ruta.get(i);
                Vertice destino = ruta.get(i + 1);

                // Mover el vehiculo progresivamente
                for (int paso = 0; paso <= 40; paso++) {

                    double progreso = paso / 40.0;

                    double nuevaX = origen.x
                            + (destino.x - origen.x) * progreso;

                    double nuevaY = origen.y
                            + (destino.y - origen.y) * progreso;

                    // Actualizar posicion
                    vehiculo.moverA(nuevaX, nuevaY);

                    // Actualizar mapa
                    SwingUtilities.invokeLater(() -> {
                        mapa.repaint();
                    });

                    // Pausa para visualizar movimiento
                    Thread.sleep(35);
                }
            }

            // Ejecutar accion al terminar la ruta
            if (alFinalizar != null) {

                SwingUtilities.invokeLater(() -> {
                    alFinalizar.run();
                });
            }

        } catch (InterruptedException ex) {

            Thread.currentThread().interrupt();

            System.out.println(
                    "Movimiento de emergencia interrumpido");
        }
    }
}
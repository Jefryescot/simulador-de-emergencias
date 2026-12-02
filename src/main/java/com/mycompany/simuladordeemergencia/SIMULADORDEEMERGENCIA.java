/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */


package com.mycompany.simuladordeemergencia;

import javax.swing.SwingUtilities;

public class SIMULADORDEEMERGENCIA {

    public static void main(String[] args) {

        // PASO 1: Crear la ciudad
        Grafo ciudad = new Grafo();

        // PASO 2: Crear 12 intersecciones
        ciudad.agregarVertice(1, 80, 80);
        ciudad.agregarVertice(2, 200, 80);
        ciudad.agregarVertice(3, 320, 80);
        ciudad.agregarVertice(4, 440, 80);

        ciudad.agregarVertice(5, 80, 200);
        ciudad.agregarVertice(6, 200, 200);
        ciudad.agregarVertice(7, 320, 200);
        ciudad.agregarVertice(8, 440, 200);

        ciudad.agregarVertice(9, 80, 320);
        ciudad.agregarVertice(10, 200, 320);
        ciudad.agregarVertice(11, 320, 320);
        ciudad.agregarVertice(12, 440, 320);

        // PASO 3: Calles horizontales
        ciudad.agregarArista(1, 2, 4);
        ciudad.agregarArista(2, 3, 5);
        ciudad.agregarArista(3, 4, 3);

        ciudad.agregarArista(5, 6, 4);
        ciudad.agregarArista(6, 7, 6);
        ciudad.agregarArista(7, 8, 4);

        ciudad.agregarArista(9, 10, 3);
        ciudad.agregarArista(10, 11, 5);
        ciudad.agregarArista(11, 12, 4);

        // Calles verticales
        ciudad.agregarArista(1, 5, 3);
        ciudad.agregarArista(5, 9, 4);

        ciudad.agregarArista(2, 6, 4);
        ciudad.agregarArista(6, 10, 3);

        ciudad.agregarArista(3, 7, 5);
        ciudad.agregarArista(7, 11, 4);

        ciudad.agregarArista(4, 8, 3);
        ciudad.agregarArista(8, 12, 5);

        // Calles de regreso
        //ciudad.agregarArista(2, 1, 4);//
        ciudad.agregarArista(3, 2, 5);
        ciudad.agregarArista(4, 3, 3);

        ciudad.agregarArista(6, 5, 4);
        //ciudad.agregarArista(7, 6, 6);//
        ciudad.agregarArista(8, 7, 4);

        ciudad.agregarArista(10, 9, 3);
        ciudad.agregarArista(11, 10, 5);
        ciudad.agregarArista(12, 11, 4);

        ciudad.agregarArista(5, 1, 3);
        ciudad.agregarArista(9, 5, 4);

        ciudad.agregarArista(6, 2, 4);
        ciudad.agregarArista(10, 6, 3);

        ciudad.agregarArista(7, 3, 5);
        ciudad.agregarArista(11, 7, 4);

        ciudad.agregarArista(8, 4, 3);
        //ciudad.agregarArista(12, 8, 5);//
        // PASO 4: Generar hospitales, bomberos y policias
        GestorSedes gestor = new GestorSedes();

        gestor.generarSedes(ciudad);

        // PASO 5: Crear el gestor de emergencias
        GestorEmergencias gestorEmergencias =
                new GestorEmergencias();

        // PASO 6: Abrir la interfaz grafica
        SwingUtilities.invokeLater(() -> {

            VentanaPrincipal ventana =
                    new VentanaPrincipal(
                            ciudad,
                            gestor,
                            gestorEmergencias);

            ventana.setVisible(true);

        });

    }
}

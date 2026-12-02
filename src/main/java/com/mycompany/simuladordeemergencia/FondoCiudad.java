/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.simuladordeemergencia;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.BasicStroke;

public class FondoCiudad {

    public static void dibujar(
            Graphics2D g2, int ancho, int alto) {

        // 1. Fondo verde de la ciudad
        g2.setColor(new Color(145, 184, 139));
        g2.fillRect(0, 0, ancho, alto);

        // 2. Dibujar las calles horizontales
        g2.setColor(new Color(70, 80, 95));

        int[] filas = {80, 200, 320};

        for (int y : filas) {
            g2.fillRect(45, y - 17, 430, 34);
        }

        // 3. Dibujar las calles verticales
        int[] columnas = {80, 200, 320, 440};

        for (int x : columnas) {
            g2.fillRect(x - 17, 45, 34, 310);
        }

        // 4. Marcas amarillas de las calles
        g2.setColor(new Color(245, 220, 130));

        g2.setStroke(new BasicStroke(
                2,
                BasicStroke.CAP_BUTT,
                BasicStroke.JOIN_ROUND,
                0,
                new float[]{10, 10},
                0));

        for (int y : filas) {
            g2.drawLine(45, y, 475, y);
        }

        for (int x : columnas) {
            g2.drawLine(x, 45, x, 355);
        }

        // Restaurar tipo de linea
        g2.setStroke(new BasicStroke(1));

        // 5. Dibujar edificios entre las calles
        for (int fila = 0; fila < 2; fila++) {

            for (int columna = 0; columna < 3; columna++) {

                int x = 105 + columna * 120;
                int y = 105 + fila * 120;

                // Acera
                g2.setColor(new Color(195, 205, 190));
                g2.fillRect(x, y, 70, 70);

                // Edificio
                g2.setColor(new Color(170, 150, 130));
                g2.fillRoundRect(
                        x + 7, y + 7,
                        56, 56, 6, 6);

                // Contorno del edificio
                g2.setColor(new Color(100, 95, 90));
                g2.drawRoundRect(
                        x + 7, y + 7,
                        56, 56, 6, 6);

                // Ventanas
                g2.setColor(new Color(190, 225, 240));

                g2.fillRect(x + 15, y + 17, 14, 12);
                g2.fillRect(x + 41, y + 17, 14, 12);

                g2.fillRect(x + 15, y + 41, 14, 12);
                g2.fillRect(x + 41, y + 41, 14, 12);
            }
        }
    }
}
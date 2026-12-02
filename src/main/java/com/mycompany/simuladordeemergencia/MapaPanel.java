/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */



package com.mycompany.simuladordeemergencia;

import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.imageio.ImageIO;

import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Color;
import java.awt.BasicStroke;
import java.awt.RenderingHints;

import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.File;
import java.net.URL;

import java.util.concurrent.CopyOnWriteArrayList;

public class MapaPanel extends JPanel {

    // ==========================================
    // 1. OBJETOS PRINCIPALES
    // ==========================================

    Grafo ciudad;
    GestorSedes gestor;
    GestorEmergencias gestorEmergencias;

    // Vehiculos visibles en el mapa
    CopyOnWriteArrayList<Vehiculo> vehiculos =
            new CopyOnWriteArrayList<>();

    // ==========================================
    // 2. IMAGENES PNG
    // ==========================================

    private BufferedImage imgAmbulancia;
    private BufferedImage imgBomberos;
    private BufferedImage imgPatrulla;

    // ==========================================
    // 3. CONSTRUCTOR
    // ==========================================

    public MapaPanel(
            Grafo ciudad,
            GestorSedes gestor,
            GestorEmergencias gestorEmergencias) {

        this.ciudad = ciudad;
        this.gestor = gestor;
        this.gestorEmergencias = gestorEmergencias;

        setBackground(Color.WHITE);

        // Cargar imagenes desde resources
        imgAmbulancia = cargarImagen("ambulancia.png");
        imgBomberos = cargarImagen("bomberos.png");
        imgPatrulla = cargarImagen("patrulla.png");

        System.out.println("===== IMAGENES =====");

        System.out.println(
                "Ambulancia: " + (imgAmbulancia != null));

        System.out.println(
                "Bomberos: " + (imgBomberos != null));

        System.out.println(
                "Patrulla: " + (imgPatrulla != null));
    }

    // ==========================================
    // 4. CARGAR IMAGENES
    // ==========================================

    private BufferedImage cargarImagen(String nombre) {

        String ruta = "/imagenes/" + nombre;

        // Primera opcion: classpath de Maven
        URL recurso = getClass().getResource(ruta);

        if (recurso != null) {

            try {

                BufferedImage imagen = ImageIO.read(recurso);

                if (imagen != null) {

                    System.out.println(
                            "Imagen cargada: " + ruta);

                    return imagen;
                }

            } catch (IOException e) {

                System.err.println(
                        "Error al cargar: " + ruta);
            }
        }

        // Segunda opcion: carpeta del proyecto
        File archivo = new File(
                "src/main/resources/imagenes/" + nombre);

        if (archivo.isFile()) {

            try {

                BufferedImage imagen = ImageIO.read(archivo);

                if (imagen != null) {

                    System.out.println(
                            "Imagen cargada desde: "
                            + archivo.getAbsolutePath());

                    return imagen;
                }

            } catch (IOException e) {

                System.err.println(
                        "Error leyendo: " + nombre);
            }
        }

        System.err.println(
                "NO SE ENCONTRO: " + nombre);

        return null;
    }

    // ==========================================
    // 5. AGREGAR VEHICULO
    // ==========================================

    public void agregarVehiculo(Vehiculo vehiculo) {

        if (!SwingUtilities.isEventDispatchThread()) {

            SwingUtilities.invokeLater(
                    () -> agregarVehiculo(vehiculo));

            return;
        }

        vehiculos.add(vehiculo);

        repaint();
    }

    // ==========================================
    // 6. ELIMINAR VEHICULO - PASO 37
    // ==========================================

    public void eliminarVehiculo(Vehiculo vehiculo) {

        if (!SwingUtilities.isEventDispatchThread()) {

            SwingUtilities.invokeLater(
                    () -> eliminarVehiculo(vehiculo));

            return;
        }

        // Quitar el vehiculo de la lista visual
        vehiculos.remove(vehiculo);

        // Actualizar el mapa
        repaint();
    }

    // ==========================================
    // 7. DIBUJAR MAPA
    // ==========================================

    @Override
    protected void paintComponent(Graphics g) {

        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g.create();

        g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        g2.setRenderingHint(
                RenderingHints.KEY_INTERPOLATION,
                RenderingHints.VALUE_INTERPOLATION_BILINEAR);

        // ======================================
        // A. FONDO URBANO
        // ======================================

        FondoCiudad.dibujar(
                g2, getWidth(), getHeight());

        // ======================================
        // B. FLECHAS Y PESOS
        // ======================================

        g2.setStroke(new BasicStroke(2));

        for (Vertice v : ciudad.vertices) {

            for (Arista a : v.calles) {

                double x1 = v.x;
                double y1 = v.y;

                double x2 = a.destino.x;
                double y2 = a.destino.y;

                double medioX = (x1 + x2) / 2.0;
                double medioY = (y1 + y2) / 2.0;

                double angulo = Math.atan2(
                        y2 - y1,
                        x2 - x1);

                // Ubicar flecha sobre la calle
                double px = x1 + (x2 - x1) * 0.65;
                double py = y1 + (y2 - y1) * 0.65;

                int largo = 10;

                int fx1 = (int) (
                        px - largo *
                        Math.cos(angulo - Math.PI / 6));

                int fy1 = (int) (
                        py - largo *
                        Math.sin(angulo - Math.PI / 6));

                int fx2 = (int) (
                        px - largo *
                        Math.cos(angulo + Math.PI / 6));

                int fy2 = (int) (
                        py - largo *
                        Math.sin(angulo + Math.PI / 6));

                // Flechas de direccion
                g2.setColor(new Color(0, 230, 180));

                g2.drawLine(
                        (int) px,
                        (int) py,
                        fx1,
                        fy1);

                g2.drawLine(
                        (int) px,
                        (int) py,
                        fx2,
                        fy2);

                // Peso de la arista
                g2.setColor(Color.WHITE);

                g2.drawString(
                        String.valueOf(a.peso),
                        (int) medioX + 5,
                        (int) medioY - 5);
            }
        }

        g2.setStroke(new BasicStroke(1));

        // ======================================
        // C. INTERSECCIONES
        // ======================================

        for (Vertice v : ciudad.vertices) {

            g2.setColor(new Color(30, 100, 220));

            g2.fillOval(
                    v.x - 10,
                    v.y - 10,
                    20,
                    20);

            g2.setColor(Color.WHITE);

            g2.drawString(
                    String.valueOf(v.id),
                    v.x - 4,
                    v.y + 4);
        }

        // ======================================
        // D. SEDES
        // ======================================

        for (Sede sede : gestor.sedes) {

            int x = sede.ubicacion.x;
            int y = sede.ubicacion.y;

            Color color;
            String letra;

            if (sede.tipo.equals("Hospital")) {

                color = new Color(40, 100, 230);
                letra = "H";

            } else if (sede.tipo.equals("Bomberos")) {

                color = Color.RED;
                letra = "B";

            } else {

                color = new Color(0, 160, 70);
                letra = "P";
            }

            g2.setColor(color);

            g2.fillRoundRect(
                    x - 12,
                    y - 12,
                    24,
                    24,
                    6,
                    6);

            g2.setColor(Color.WHITE);

            g2.drawString(
                    letra,
                    x - 4,
                    y + 4);
        }

        // ======================================
        // E. EMERGENCIAS ACTIVAS
        // ======================================

        for (Emergencia emergencia :
                gestorEmergencias.emergencias) {

            // No dibujar emergencias atendidas
            if ("Atendida".equals(emergencia.estado)) {
                continue;
            }

            int x = emergencia.ubicacion.x;
            int y = emergencia.ubicacion.y;

            // Indicador naranja
            g2.setColor(Color.ORANGE);

            g2.fillOval(
                    x + 8,
                    y - 28,
                    22,
                    22);

            // Signo de emergencia
            g2.setColor(Color.BLACK);

            g2.drawString(
                    "!",
                    x + 17,
                    y - 12);
        }

        // ======================================
        // F. VEHICULOS PNG CON GIRO
        // ======================================

        for (Vehiculo vehiculo : vehiculos) {

            // Obtener coordenadas actuales
            double[] posicion =
                    vehiculo.obtenerPosicion();

            int x = (int) posicion[0];
            int y = (int) posicion[1];

            // Angulo del movimiento
            double angulo = vehiculo.obtenerAngulo();

            BufferedImage imagen = null;

            // Seleccionar la imagen adecuada
            if (vehiculo.tipo.equalsIgnoreCase("Ambulancia")) {

                imagen = imgAmbulancia;

            } else if (vehiculo.tipo.equalsIgnoreCase("Bomberos")
                    || vehiculo.tipo.equalsIgnoreCase("Camion")) {

                imagen = imgBomberos;

            } else if (vehiculo.tipo.equalsIgnoreCase("Patrulla")
                    || vehiculo.tipo.equalsIgnoreCase("Policia")) {

                imagen = imgPatrulla;
            }

            // Crear contexto independiente
            Graphics2D gVehiculo =
                    (Graphics2D) g2.create();

            // Girar alrededor del centro del vehiculo
            gVehiculo.rotate(angulo, x, y);

            if (imagen != null) {

                gVehiculo.drawImage(
                        imagen,
                        x - 15,
                        y - 22,
                        30,
                        44,
                        null);

            } else {

                // Respaldo si falta el PNG
                gVehiculo.setColor(Color.YELLOW);

                gVehiculo.fillRoundRect(
                        x - 13,
                        y - 9,
                        26,
                        18,
                        6,
                        6);

                gVehiculo.setColor(Color.BLACK);

                gVehiculo.drawRoundRect(
                        x - 13,
                        y - 9,
                        26,
                        18,
                        6,
                        6);

                gVehiculo.drawString(
                        "V",
                        x - 4,
                        y + 4);
            }

            gVehiculo.dispose();
        }

        // Liberar contexto grafico principal
        g2.dispose();
    }
}

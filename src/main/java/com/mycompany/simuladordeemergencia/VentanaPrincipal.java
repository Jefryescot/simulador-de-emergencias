/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


package com.mycompany.simuladordeemergencia;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class VentanaPrincipal extends JFrame {

    // ==========================================
    // 1. OBJETOS DEL SIMULADOR
    // ==========================================

    private final Grafo ciudad;
    private final GestorSedes gestor;
    private final GestorEmergencias gestorEmergencias;

    private final MapaPanel mapa;

    // Lista circular doblemente enlazada
    private final ListaHistorial historial =
            new ListaHistorial();

    // ==========================================
    // 2. COMPONENTES VISUALES
    // ==========================================

    private JButton btnEmergencia;
    private JButton btnPrimera;
    private JButton btnUltima;
    private JButton btnAnterior;
    private JButton btnSiguiente;

    private JLabel lblContador;
    private JTextArea txtHistorial;

    // ==========================================
    // 3. CONSTRUCTOR
    // ==========================================

    public VentanaPrincipal(
            Grafo ciudad,
            GestorSedes gestor,
            GestorEmergencias gestorEmergencias) {

        this.ciudad = ciudad;
        this.gestor = gestor;
        this.gestorEmergencias = gestorEmergencias;

        setTitle("SIMULADOR DE ATENCION DE EMERGENCIAS");

        setSize(850, 650);
        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLayout(new BorderLayout(8, 8));

        // Crear mapa
        mapa = new MapaPanel(
                ciudad, gestor, gestorEmergencias);

        add(mapa, BorderLayout.CENTER);

        // ======================================
        // PANEL INFERIOR
        // ======================================

        JPanel panelInferior = new JPanel(
                new BorderLayout(5, 5));

        JPanel panelGeneracion = new JPanel();

        btnEmergencia = new JButton(
                "GENERAR EMERGENCIA");

        lblContador = new JLabel(
                "Emergencias generadas: 0/3");

        panelGeneracion.add(btnEmergencia);
        panelGeneracion.add(lblContador);

        panelInferior.add(
                panelGeneracion,
                BorderLayout.NORTH);

        // ======================================
        // AREA DE HISTORIAL
        // ======================================

        txtHistorial = new JTextArea(6, 35);

        txtHistorial.setEditable(false);

        txtHistorial.setText(
                "Todavia no hay emergencias atendidas.");

        JScrollPane scrollHistorial =
                new JScrollPane(txtHistorial);

        panelInferior.add(
                scrollHistorial,
                BorderLayout.CENTER);

        // ======================================
        // BOTONES DE NAVEGACION
        // ======================================

        JPanel panelBotones = new JPanel();

        btnPrimera = new JButton("Primera");
        btnAnterior = new JButton("Anterior");
        btnSiguiente = new JButton("Siguiente");
        btnUltima = new JButton("Ultima");

        panelBotones.add(btnPrimera);
        panelBotones.add(btnAnterior);
        panelBotones.add(btnSiguiente);
        panelBotones.add(btnUltima);

        panelInferior.add(
                panelBotones,
                BorderLayout.SOUTH);

        add(panelInferior, BorderLayout.SOUTH);

        // ======================================
        // 4. EVENTOS DE BOTONES
        // ======================================

        btnEmergencia.addActionListener(
                e -> generarEmergencia());

        btnPrimera.addActionListener(
                e -> mostrarRegistro(historial.primera()));

        btnAnterior.addActionListener(
                e -> mostrarRegistro(historial.anterior()));

        btnSiguiente.addActionListener(
                e -> mostrarRegistro(historial.siguiente()));

        btnUltima.addActionListener(
                e -> mostrarRegistro(historial.ultima()));

        actualizarBotonesHistorial();
    }

    // ==========================================
    // 5. GENERAR EMERGENCIA
    // ==========================================

    private void generarEmergencia() {

        Emergencia nueva =
                gestorEmergencias.generarEmergencia(ciudad);

        if (nueva == null) {

            btnEmergencia.setEnabled(false);

            JOptionPane.showMessageDialog(
                    this,
                    "Se alcanzo el limite de 3 emergencias.");

            return;
        }

        // Actualizar contador
        int cantidad =
                gestorEmergencias.cantidadGenerada;

        lblContador.setText(
                "Emergencias generadas: "
                + cantidad + "/3");

        // No permitir una cuarta emergencia
        if (cantidad >= 3) {
            btnEmergencia.setEnabled(false);
        }

        mapa.repaint();

        // ======================================
        // BUSCAR SEDE MAS CERCANA
        // ======================================

        Sede salida =
                gestor.buscarSedeCercana(ciudad, nueva);

        if (salida == null) {

            nueva.estado = "Sin sede disponible";

            mapa.repaint();

            JOptionPane.showMessageDialog(
                    this,
                    "No existe una sede accesible para "
                    + "la emergencia " + nueva.id);

            return;
        }

        nueva.sedeSalida = salida;

        // ======================================
        // 6. CALCULAR RUTA DE IDA
        // ======================================

        ArrayList<Vertice> rutaIda =
                ciudad.obtenerRuta(
                        salida.ubicacion.id,
                        nueva.ubicacion.id);

        if (rutaIda == null || rutaIda.isEmpty()) {

            nueva.estado = "Sin ruta de ida";

            mapa.repaint();

            JOptionPane.showMessageDialog(
                    this,
                    "No existe ruta de ida para "
                    + "la emergencia " + nueva.id);

            return;
        }

        // Elegir vehiculo compatible
        String tipoVehiculo;

        if (nueva.tipo.equals("Accidente")) {

            tipoVehiculo = "Ambulancia";

        } else if (nueva.tipo.equals("Incendio")) {

            tipoVehiculo = "Bomberos";

        } else {

            tipoVehiculo = "Patrulla";
        }

        // Crear vehiculo
        Vehiculo vehiculo = new Vehiculo(
                tipoVehiculo, salida.ubicacion);

        vehiculo.asignarRuta(rutaIda);

        // Agregarlo al mapa
        mapa.agregarVehiculo(vehiculo);

        nueva.estado = "En camino";

        mapa.repaint();

        // ======================================
        // 7. HILO DE IDA
        // ======================================

        HiloEmergencia hiloIda =
                new HiloEmergencia(
                        vehiculo,
                        rutaIda,
                        mapa,
                        () -> {

                            nueva.estado = "Atendiendo";

                            mapa.repaint();

                            iniciarRegreso(nueva, vehiculo);
                        });

        hiloIda.start();
    }

    // ==========================================
    // 8. REGRESO A UNA SEDE COMPATIBLE
    // ==========================================

    private void iniciarRegreso(
            Emergencia emergencia,
            Vehiculo vehiculo) {

        // Calcular la sede mas cercana
        // desde el lugar del incidente
        Sede regreso =
                gestor.buscarSedeRegreso(
                        ciudad, emergencia);

        if (regreso == null) {

            emergencia.estado = "Sin ruta de regreso";

            mapa.repaint();

            JOptionPane.showMessageDialog(
                    this,
                    "No existe sede accesible para "
                    + "el regreso de la emergencia "
                    + emergencia.id);

            return;
        }

        emergencia.sedeRegreso = regreso;

        // Obtener ruta de regreso
        ArrayList<Vertice> rutaRegreso =
                ciudad.obtenerRuta(
                        emergencia.ubicacion.id,
                        regreso.ubicacion.id);

        if (rutaRegreso == null
                || rutaRegreso.isEmpty()) {

            emergencia.estado = "Sin ruta de regreso";

            mapa.repaint();

            JOptionPane.showMessageDialog(
                    this,
                    "No existe ruta de regreso para "
                    + "la emergencia " + emergencia.id);

            return;
        }

        vehiculo.asignarRuta(rutaRegreso);

        emergencia.estado = "Regresando";

        mapa.repaint();

        // ======================================
        // 9. HILO DE REGRESO - PASO 37
        // ======================================

        HiloEmergencia hiloRegreso =
                new HiloEmergencia(
                        vehiculo,
                        rutaRegreso,
                        mapa,
                        () -> {

                            // Emergencia completada
                            emergencia.estado = "Atendida";

                            // Registrar en lista circular doble
                            registrarResultado(emergencia);

                            // NUEVO: retirar vehiculo del mapa
                            mapa.eliminarVehiculo(vehiculo);
                        });

        hiloRegreso.start();
    }

    // ==========================================
    // 10. REGISTRAR EN HISTORIAL
    // ==========================================

    private void registrarResultado(
            Emergencia emergencia) {

        // Garantizar que se ejecute en EDT
        if (!SwingUtilities.isEventDispatchThread()) {

            SwingUtilities.invokeLater(
                    () -> registrarResultado(emergencia));

            return;
        }

        // Registrar solo emergencias atendidas
        if (!"Atendida".equals(emergencia.estado)) {
            return;
        }

        historial.insertar(emergencia);

        actualizarBotonesHistorial();

        mostrarRegistro(historial.ultima());

        // Ocultar signo de emergencia
        mapa.repaint();
    }

    // ==========================================
    // 11. MOSTRAR HISTORIAL
    // ==========================================

    private void mostrarRegistro(
            Emergencia emergencia) {

        if (emergencia == null) {

            txtHistorial.setText(
                    "Todavia no hay emergencias atendidas.");

            return;
        }

        String salida = "No asignada";
        String regreso = "No asignada";

        if (emergencia.sedeSalida != null) {

            salida =
                    emergencia.sedeSalida.tipo
                    + " (vertice "
                    + emergencia.sedeSalida.ubicacion.id
                    + ")";
        }

        if (emergencia.sedeRegreso != null) {

            regreso =
                    emergencia.sedeRegreso.tipo
                    + " (vertice "
                    + emergencia.sedeRegreso.ubicacion.id
                    + ")";
        }

        String informacion =
                "EMERGENCIA #" + emergencia.id + "\n"
                + "---------------------------------\n"
                + "Tipo: " + emergencia.tipo + "\n"
                + "Ubicacion: Vertice "
                + emergencia.ubicacion.id + "\n"
                + "Sede de salida: " + salida + "\n"
                + "Sede de regreso: " + regreso + "\n"
                + "Estado: " + emergencia.estado;

        txtHistorial.setText(informacion);
    }

    // ==========================================
    // 12. ACTUALIZAR BOTONES
    // ==========================================

    private void actualizarBotonesHistorial() {

        boolean hayRegistros =
                !historial.estaVacia();

        btnPrimera.setEnabled(hayRegistros);
        btnUltima.setEnabled(hayRegistros);
        btnAnterior.setEnabled(hayRegistros);
        btnSiguiente.setEnabled(hayRegistros);
    }
}
